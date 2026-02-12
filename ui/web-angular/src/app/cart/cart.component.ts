import { Component, OnInit, Inject, PLATFORM_ID } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { isPlatformBrowser } from '@angular/common';

import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { DialogModule } from 'primeng/dialog';

import { CartService } from '../services/cart.service';
import { OrderService } from '../services/order.service';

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
  // SESSION
  // =========================
  sessionId!: string;

  // =========================
  // CART DATA
  // =========================
  items: any[] = [];

  subTotal: number = 0;
  gstTotal: number = 0;
  grandTotal: number = 0;
  gstRate: number = 5; // 🔥 Fixed 5% GST

  // =========================
  // UI STATE
  // =========================
  showDetailsDialog = false;
  selectedProduct: any = null;

  createUser = false;

  constructor(
    public cartService: CartService,
    private orderService: OrderService,
    private router: Router,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {}

  // =========================
  // INIT
  // =========================
  ngOnInit(): void {
    this.initSession();
    this.refresh();
  }

  private initSession(): void {

    if (!isPlatformBrowser(this.platformId)) return;

    // Use the same session ID as CartService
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
    localStorage.setItem('CART_SESSION_ID', sid);
    this.sessionId = sid;
  }

  // =========================
  // REFRESH CART + TOTALS
  // =========================
  refresh(): void {
    this.items = this.cartService.getCartItems() || [];
    this.calculateTotals();
  }

  // =========================
  // CALCULATE TOTALS (UI SIDE)
  // =========================
private calculateTotals(): void {

  const GST_RATE = 5;

  let totalIncludingGst = 0;

  // 1️⃣ Calculate total (already inclusive)
  this.items.forEach(item => {
    totalIncludingGst += Number(item.price) * Number(item.quantity);
  });

  // 2️⃣ Extract GST portion
  this.gstTotal = +(totalIncludingGst * GST_RATE / (100 + GST_RATE)).toFixed(2);

  // 3️⃣ Subtotal (without GST)
  this.subTotal = +(totalIncludingGst - this.gstTotal).toFixed(2);

  // 4️⃣ Grand Total (same as totalIncludingGst)
  this.grandTotal = +totalIncludingGst.toFixed(2);
}


  // =========================
  // INCREASE QTY
  // =========================
  increase(slotId: string): void {
    this.cartService.updateQuantity?.(slotId, +1);
    this.refresh();
  }

  // =========================
  // DECREASE QTY
  // =========================
  decrease(slotId: string): void {
    this.cartService.updateQuantity?.(slotId, -1);
    this.refresh();
  }

  // =========================
  // DIRECT QUANTITY INPUT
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
  // REMOVE ITEM
  // =========================
  removeItem(slotId: string): void {
    if (!slotId) return;

    this.cartService.removeItem(slotId)?.subscribe({
      next: () => {
        this.refresh();
      },
      error: (err) => {
        console.error('❌ Failed to remove item', err);
      }
    });
  }

  // =========================
  // PROCEED TO PAYMENT
  // =========================
  proceedToPay(): void {

    const cart = this.cartService.getCartSnapshot();

    if (!cart || cart.items.length === 0) {
      alert('Cart is empty');
      return;
    }

    if (!cart.cartId) {
      alert('Cart ID is missing. Please try again.');
      return;
    }

    console.log('💳 PROCEED TO CHECKOUT - Cart snapshot:', cart);
    console.log('💳 PROCEED TO CHECKOUT - Using sessionId:', cart.sessionId);

    const orderPayload = {
      sessionId: cart.sessionId, // Use sessionId from cart snapshot
      vmMchId: cart.machineId,
      cartId: cart.cartId,
      paidStatus: 1,
      status: 1,
      paymentReference: 'PAY_' + Date.now(),

      totalQuantity: cart.items.reduce(
        (s, i) => s + i.quantity, 0
      ),

      totalAmount: this.grandTotal,

      items: cart.items.map(i => ({
        itemId: Number(i.product.productId),
        itemStatus: 1,
        unitPrice: Number(i.price),
        totalQuantity: i.quantity,
        totalAmount: i.price * i.quantity
      }))
    };

    console.log('💳 PROCEED TO CHECKOUT - Order payload:', orderPayload);

    this.router.navigate(['/loading']);

    this.orderService.createOrder(orderPayload).subscribe({
      next: (res) => {

        console.log('✅ Order success:', res);
        const orderId = res?.data?.orderId;

         if (orderId) {

      // Store globally
      this.orderService.setOrderId(orderId);

      // Clear cart
      this.cartService.clear();
      localStorage.removeItem('CART_SESSION_ID');

      // Continue flow
      this.router.navigate(['/payment-success']);

    } else {
      console.error('OrderId missing in response');
    }
        // Clear cart
        this.cartService.clear();
        localStorage.removeItem('CART_SESSION_ID');

        // Reset totals
        this.subTotal = 0;
        this.gstTotal = 0;
        this.grandTotal = 0;

        setTimeout(() => {
          this.router.navigate(['/payment-success'], {
            state: { order: res }
          });
        }, 1500);
      },
      error: (err) => {
        console.error('❌ Order failed', err);
        alert('Payment failed. Try again.');
        this.router.navigate(['/cart']);
      }
    });
  }

  // =========================
  // NAVIGATION
  // =========================
  goToDashboard(): void {
    this.router.navigate(['/dashboard']);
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