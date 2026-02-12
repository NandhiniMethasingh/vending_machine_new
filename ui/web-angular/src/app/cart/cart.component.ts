import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { DialogModule } from 'primeng/dialog';

import { CartService } from '../services/cart.service';
import { OrderService } from '../services/order.service';

import { Inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';


@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    ButtonModule,
    CardModule,
    DialogModule
  ],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.scss']
})
export class CartComponent implements OnInit {

  // =========================
  // 🔐 SESSION
  // =========================
  sessionId!: string;

  // =========================
  // 🛒 CART DATA
  // =========================
  items: any[] = [];
  subTotal = 0;
  gstTotal = 0;
  grandTotal = 0;
  gstRate: any;

  // =========================
  // 🧾 UI STATE
  // =========================
  showDetailsDialog = false;
  selectedProduct: any = null;
  // ⭐ Added for checkbox //
  accountCreated = false;
  name = '';
  phone = '';
  email = '';
  password = '';  
  formSubmitted = false;


  // =========================
  // 👤 GUEST USER FORM
  // =========================
  createUser = false;
  customerName: string = '';
  customerEmail: string = '';
  customerPhone: string = '';

  customerPassword: string = '';


  constructor(
  public cartService: CartService,
  private orderService: OrderService,
  private router: Router,
  @Inject(PLATFORM_ID) private platformId: Object
) {}

  // =========================
  // 🔁 INIT
  // =========================
  ngOnInit(): void {
    this.initSession();
    this.refresh();
  }

  private initSession(): void {

  // 🚫 Prevent SSR crash
  if (!isPlatformBrowser(this.platformId)) {
    return;
  }

  // ✅ Use CartService's sessionId instead of generating new one
  const cartSnapshot = this.cartService.getCartSnapshot();
  if (cartSnapshot && cartSnapshot.sessionId) {
    this.sessionId = cartSnapshot.sessionId;
    console.log('🔐 Using sessionId from CartService:', this.sessionId);
    return;
  }

  // Fallback: Check localStorage for CART_SESSION_ID (set by CartService)
  let sid = localStorage.getItem('CART_SESSION_ID');
  if (sid) {
    this.sessionId = sid;
    console.log('🔐 Using sessionId from localStorage (CART_SESSION_ID):', this.sessionId);
    return;
  }

  // Last resort: Generate new session (shouldn't happen in normal flow)
  console.warn('⚠️ No sessionId found in CartService or localStorage, generating new one');
  sid = crypto.randomUUID();
  localStorage.setItem('sessionId', sid);
  this.sessionId = sid;
}


  // =========================
  // 🔁 REFRESH CART + TOTALS
  // =========================
  refresh(): void {
    this.items = this.cartService.getCartItems() || [];

    const cart = this.cartService.getCartSnapshot();
    if (!cart) return;

    this.cartService.getCartTotals(cart.cartId).subscribe({
      next: (res) => {
        this.subTotal = res.subTotal;
        this.gstTotal = res.gstAmount;
        this.grandTotal = res.totalAmount;
        this.gstRate = res.gstRate;
      },
      error: (err) => {
        console.error('❌ Failed to load cart totals', err);
      }
    });
  }

  // =========================
  // ➕ INCREASE QTY
  // =========================
  increase(slotId: string): void {
    this.cartService.updateQuantity?.(slotId, +1);
    this.refresh();
  }

  // =========================
  // ➖ DECREASE QTY
  // =========================
  decrease(slotId: string): void {
    this.cartService.updateQuantity?.(slotId, -1);
    this.refresh();
  }

  // =========================
  // ✍ DIRECT QUANTITY INPUT
  // =========================
  setQuantity(slotId: string, value: number): void {
    const qty = Math.max(1, Number(value) || 1);
    const item = this.items.find(i => i.slotId === slotId);
    if (!item) return;

    const diff = qty - item.quantity;
    if (diff !== 0) {
      this.cartService.updateQuantity?.(slotId, diff);
    }

    this.refresh();
  }

  onQuantityInput(slotId: string, event: any): void {
    if (event.target.value !== '') {
      this.setQuantity(slotId, Number(event.target.value));
    }
  }

  onQuantityBlur(slotId: string, event: any): void {
    const value = Number(event.target.value);
    if (!value || value < 1) {
      this.setQuantity(slotId, 1);
    }
  }

  // =========================
  // 🔍 PRODUCT DETAILS
  // =========================
  openDetails(item: any): void {
    this.selectedProduct = item;
    this.showDetailsDialog = true;
  }

  closeDetails(): void {
    this.selectedProduct = null;
    this.showDetailsDialog = false;
  }
removeItem(slotId: string): void {
  if (!slotId) return;

  this.cartService.removeItem(slotId)?.subscribe({
    next: () => {
      console.log('🗑 Item removed from cart');
      this.refresh(); // reload cart from backend
    },
    error: (err) => {
      console.error('❌ Failed to remove item', err);
    }
  });
}
  // =========================
  // 💳 PROCEED TO PAYMENT
  // =========================
  proceedToPay(): void {

    const cart = this.cartService.getCartSnapshot();

    if (!cart || cart.items.length === 0) {
      alert('Cart is empty');
      return;
    }

    console.log('💳 PROCEED TO CHECKOUT - Sending sessionId:', this.sessionId);
    console.log('💳 PROCEED TO CHECKOUT - Cart snapshot:', cart);

    const orderPayload = {
      sessionId: this.sessionId,
      vmMchId: cart.machineId,
      cartId: cart.cartId,
      paidStatus: 1,
      status: 1,
      paymentReference: 'PAY_' + Date.now(),

      totalQuantity: cart.items.reduce(
        (s, i) => s + i.quantity, 0
      ),

      totalAmount: cart.items.reduce(
        (s, i) => s + (i.price * i.quantity), 0
      ),

      items: cart.items.map(i => ({
        itemId: Number(i.product.productId),
        itemStatus: 1,
        unitPrice: Number(i.price),
        totalQuantity: i.quantity,
        totalAmount: i.price * i.quantity
      }))
    };

    this.router.navigate(['/loading']);

    this.orderService.createOrder(orderPayload).subscribe({
      next: (res) => {
        // ✅ 1. CLEAR CART COMPLETELY
        this.cartService.clear();

        // ✅ 2. OPTIONAL: Clear dashboard total
        this.subTotal = 0;
        this.gstTotal = 0;
        this.grandTotal = 0;
        setTimeout(() => {
          this.router.navigate(['/payment-success'], {
            state: { order: res }
          });
        }, 2000);
      },
      error: (err) => {
        console.error('❌ Order failed', err);
        alert('Payment failed. Try again.');
        this.router.navigate(['/cart']);
      }
    });
  }

  // =========================
  // 🔀 NAVIGATION
  // =========================
  goToDashboard(): void {
    this.router.navigate(['/dashboard']);
  }

  goToCheckout(): void {
    this.router.navigate(['/checkout']);
  }

  goToSignin(): void {
    this.router.navigate(['/signin']);
  }

  goToCreate(): void {
    this.router.navigate(['/create-account']);
  }

onCreateUserToggle() {
  if (this.createUser) {
    setTimeout(() => {
      this.router.navigate(['/create-account'], {
        queryParams: { from: 'cart' }
      });
    }, 150);
  }
}

}