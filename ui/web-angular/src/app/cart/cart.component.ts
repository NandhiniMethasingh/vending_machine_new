import { Component } from '@angular/core';
import { CartService } from '../services/cart.service';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { CommonModule } from '@angular/common';
import { DialogModule } from 'primeng/dialog';
import { Router } from '@angular/router';
import { BehaviorSubject } from 'rxjs';
import { FormsModule } from '@angular/forms';
import { OrderService } from '../services/order.service';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, FormsModule, ButtonModule, CardModule, DialogModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.scss']
})
export class CartComponent {

  items: any[] = [];

  // totals like Swiggy / Zomato layout
  subTotal = 0;
  gstTotal = 0;
  grandTotal = 0;

  showDetailsDialog = false;
  selectedProduct: any = null;

  // ⭐ Added for checkbox
  createUser: boolean = false;

  constructor(
    public cartService: CartService,
    private orderService: OrderService,
    private router: Router
  ) {
    this.refresh();
  }

  // =========================
  // 🔁 REFRESH CART + TOTALS
  // =========================
refresh() {
  // load cart items
  if (typeof this.cartService.getCartItems === 'function') {
    this.items = this.cartService.getCartItems() || [];
  } else {
    // fallback
    // @ts-ignore
    this.items = this.cartService.items || [];
  }

  // =========================
  // 🧮 CALCULATE SUB TOTAL
  // =========================
      this.subTotal = this.items.reduce((sum, item) => {
        return sum + (item.price * item.quantity);
      }, 0);

      this.gstTotal = Number((this.subTotal * 0.05).toFixed(2));

      this.grandTotal = Number((this.subTotal + this.gstTotal).toFixed(2));

}

  // =========================
  // 🔼 INCREASE QTY
  // =========================
  increase(slotId: string) {
    if (typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, +1);
    }
    this.refresh();
  }

  // =========================
  // 🔽 DECREASE QTY
  // =========================
  decrease(slotId: string) {
    if (typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, -1);
    }
    this.refresh();
  }

  // =========================
  // ✍ DIRECT QUANTITY INPUT
  // =========================
  setQuantity(slotId: string, value: number) {
    const qty = Math.max(1, Number(value) || 1);

    const item = this.items.find(i => i.slotId === slotId);
    if (!item) return;

    const diff = qty - item.quantity;

    if (diff !== 0 && typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, diff);
    }

    this.refresh();
  }

  onQuantityInput(slotId: string, event: any) {
    const value = event.target.value;
    if (value === '' || value === null) return;
    this.setQuantity(slotId, Number(value));
  }

  onQuantityBlur(slotId: string, event: any) {
    const value = Number(event.target.value);
    if (!value || value < 1) {
      this.setQuantity(slotId, 1);
    }
  }

  // =========================
  // 🔍 PRODUCT DETAILS POPUP
  // =========================
  openDetails(item: any) {
    this.selectedProduct = item;
    this.showDetailsDialog = true;
  }

  closeDetails() {
    this.selectedProduct = null;
    this.showDetailsDialog = false;
  }

  // ⭐⭐⭐ ADDED – VIEW MENU HANDLER
  viewMenu(item: any) {
    this.openDetails(item);
  }

  // =========================
  // ✔ PROCEED TO CHECKOUT
  // =========================
  goToCheckout() {
    this.router.navigate(['/checkout']);
  }
  goToSignin() {
  this.router.navigate(['/signin']);
}
  goToCreate() {
  this.router.navigate(['/create-account']);
}
skip() {
  this.createUser = false;
}

createAccount() {
  console.log("Account create clicked");
}

<<<<<<< HEAD
=======
// proceedToPay() {
//   this.router.navigate(['/loading']);
//      setTimeout(() => {
//       this.router.navigate(['/payment-success']);
//    }, 2000);
// }

>>>>>>> 8be485c057dbb98937ab16607fc42ff4162ec8b6

proceedToPay() {

  const cart = this.cartService.getCartSnapshot();

  if (!cart || cart.items.length === 0) {
    alert('Cart is empty');
    return;
  }
  
  // this.cartService.updateCartStatus(
  //   cart.machineId,
  //   cart.cartId,
  //   2 // CHECKED_OUT
  // );
  

  // 🔹 Build order payload
  const orderPayload = {
    sessionId: cart.sessionId,
    vmMchId: cart.machineId,
    cartId: cart.cartId,
    paidStatus: 1,           // mock success
    status: 1,               // CREATED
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

  // 🔹 Show loading screen
  this.router.navigate(['/loading']);

  // 🔹 Create order
  this.orderService.createOrder(orderPayload).subscribe({
    next: (res) => {
      console.log('✅ Order created:', res);

      // ⏳ Simulate payment processing delay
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

<<<<<<< HEAD
=======



>>>>>>> 8be485c057dbb98937ab16607fc42ff4162ec8b6
  // =========================
  // 🔙 CONTINUE SHOPPING / DASHBOARD
  // =========================
  goToDashboard() {
    this.router.navigate(['/dashboard']);
  }

}
