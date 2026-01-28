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
  gstRate: any;

  showDetailsDialog = false;
  selectedProduct: any = null;

  // ⭐ Added for checkbox
  createUser: boolean = false;
  accountCreated = false;
  username = '';
  phone = '';
  email = '';  
  formSubmitted = false;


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
  this.items = this.cartService.getCartItems() || [];

  const cart = this.cartService.getCartSnapshot();
  if (!cart) return;

  this.cartService.getCartTotals(cart.cartId).subscribe(res => {
    this.subTotal = res.subTotal;
    this.gstTotal = res.gstAmount;
    this.grandTotal = res.totalAmount;
    this.gstRate = res.gstRate;
  });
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
  this.formSubmitted = true;

  // Phone must be 10 digits
  const phoneValid = /^[0-9]{10}$/.test(this.phone);

  // Basic email validation
  const emailValid = /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.email);

  if (!this.username || !phoneValid || !emailValid) {
    return; // Stop if invalid
  }

  console.log("Account create clicked");

  // Reset form
  this.username = '';
  this.phone = '';
  this.email = '';
  this.formSubmitted = false;

  // Hide form
  this.createUser = false;

  // Show success message
  this.accountCreated = true;
  setTimeout(() => this.accountCreated = false, 3000);
}



// proceedToPay() {
//   this.router.navigate(['/loading']);
//      setTimeout(() => {
//       this.router.navigate(['/payment-success']);
//    }, 2000);
// }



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


  goToDashboard() {
    this.router.navigate(['/dashboard']);
  }

}


// import { Component, OnInit } from '@angular/core';
// import { CartService } from '../services/cart.service';
// import { Router } from '@angular/router';
// import { CommonModule } from '@angular/common';
// import { FormsModule } from '@angular/forms';
// import { ButtonModule } from 'primeng/button';
// import { CardModule } from 'primeng/card';
// import { OrderService } from '../services/order.service';

// @Component({
//   selector: 'app-cart',
//   standalone: true,
//   imports: [CommonModule, FormsModule, ButtonModule, CardModule],
//   templateUrl: './cart.component.html',
//   styleUrls: ['./cart.component.scss']
// })
// export class CartComponent implements OnInit {

//   items: any[] = [];

//   subTotal = 0;
//   gstTotal = 0;
//   grandTotal = 0;
//   gstRate = 0;

//   constructor(
//     private cartService: CartService,
//     private orderService: OrderService,
//     private router: Router
//   ) {}

//   ngOnInit() {
//     this.refresh();
//   }

//   refresh() {
//     this.items = this.cartService.getCartItems();

//     const cart = this.cartService.getCartSnapshot();
//     if (!cart) return;

//     this.cartService.getCartTotals(cart.cartId).subscribe(res => {
//       this.subTotal = res.data.subTotal;
//       this.gstTotal = res.data.gstTotal;
//       this.grandTotal = res.data.finalTotal;
//       this.gstRate = res.data.gstRate;
//     });
//   }

//   increase(slotId: string) {
//     this.cartService.updateQuantity(slotId, +1);
//     this.refresh();
//   }

//   decrease(slotId: string) {
//     this.cartService.updateQuantity(slotId, -1);
//     this.refresh();
//   }

//   proceedToPay() {
//     const cart = this.cartService.getCartSnapshot();
//     if (!cart || cart.items.length === 0) {
//       alert('Cart is empty');
//       return;
//     }

//     const orderPayload = {
//       sessionId: cart.sessionId,
//       vmMchId: cart.machineId,
//       cartId: cart.cartId,
//       paidStatus: 1,
//       status: 1,
//       paymentReference: 'PAY_' + Date.now(),
//       totalQuantity: cart.items.reduce((s, i) => s + i.quantity, 0),
//       totalAmount: this.grandTotal,
//       items: cart.items.map(i => ({
//         itemId: Number(i.product.productId),
//         itemStatus: 1,
//         unitPrice: Number(i.price),
//         totalQuantity: i.quantity,
//         totalAmount: i.price * i.quantity
//       }))
//     };

//     this.router.navigate(['/loading']);

//     this.orderService.createOrder(orderPayload).subscribe({
//       next: res => {
//         setTimeout(() => {
//           this.cartService.clear();
//           this.router.navigate(['/payment-success'], { state: { order: res } });
//         }, 1500);
//       },
//       error: () => {
//         alert('Payment failed');
//         this.router.navigate(['/cart']);
//       }
//     });
//   }

//   goToDashboard() {
//     this.router.navigate(['/dashboard']);
//   }
// }
