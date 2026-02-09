// /*import { Component } from '@angular/core';
// import { CartService } from '../services/cart.service';
// import { CardModule } from 'primeng/card';
// import { ButtonModule } from 'primeng/button';
// import { CommonModule } from '@angular/common';
// import { DialogModule } from 'primeng/dialog';
// import { Router } from '@angular/router';
// import { BehaviorSubject } from 'rxjs';
// import { FormsModule } from '@angular/forms';
// import { OrderService } from '../services/order.service';

// @Component({
//   selector: 'app-cart',
//   standalone: true,
//   imports: [CommonModule, FormsModule, ButtonModule, CardModule, DialogModule],
//   templateUrl: './cart.component.html',
//   styleUrls: ['./cart.component.scss']
// })
// export class CartComponent {

//   items: any[] = [];

//   // totals like Swiggy / Zomato layout
//   subTotal = 0;
//   gstTotal = 0;
//   grandTotal = 0;
//   gstRate: any;

//   showDetailsDialog = false;
//   selectedProduct: any = null;

//   // ⭐ Added for checkbox
//   createUser: boolean = false;
//   accountCreated = false;
//   username = '';
//   phone = '';
//   email = '';  
//   formSubmitted = false;
//   customerName: any;
//   customerEmail: any;
//   customerPhone: any;


//   constructor(
//     public cartService: CartService,
//     private orderService: OrderService,
//     private router: Router
//   ) {
//     this.refresh();
//   }

//   // =========================
//   // 🔁 REFRESH CART + TOTALS
//   // =========================
// refresh() {
//   this.items = this.cartService.getCartItems() || [];

//   const cart = this.cartService.getCartSnapshot();
//   if (!cart) return;

//   this.cartService.getCartTotals(cart.cartId).subscribe(res => {
//     this.subTotal = res.subTotal;
//     this.gstTotal = res.gstAmount;
//     this.grandTotal = res.totalAmount;
//     this.gstRate = res.gstRate;
//   });
// }


//   // =========================
//   // 🔼 INCREASE QTY
//   // =========================
//   increase(slotId: string) {
//     if (typeof this.cartService.updateQuantity === 'function') {
//       this.cartService.updateQuantity(slotId, +1);
//     }
//     this.refresh();
//   }

//   // =========================
//   // 🔽 DECREASE QTY
//   // =========================
//   decrease(slotId: string) {
//     if (typeof this.cartService.updateQuantity === 'function') {
//       this.cartService.updateQuantity(slotId, -1);
//     }
//     this.refresh();
//   }

//   // =========================
//   // ✍ DIRECT QUANTITY INPUT
//   // =========================
//   setQuantity(slotId: string, value: number) {
//     const qty = Math.max(1, Number(value) || 1);

//     const item = this.items.find(i => i.slotId === slotId);
//     if (!item) return;

//     const diff = qty - item.quantity;

//     if (diff !== 0 && typeof this.cartService.updateQuantity === 'function') {
//       this.cartService.updateQuantity(slotId, diff);
//     }

//     this.refresh();
//   }

//   onQuantityInput(slotId: string, event: any) {
//     const value = event.target.value;
//     if (value === '' || value === null) return;
//     this.setQuantity(slotId, Number(value));
//   }

//   onQuantityBlur(slotId: string, event: any) {
//     const value = Number(event.target.value);
//     if (!value || value < 1) {
//       this.setQuantity(slotId, 1);
//     }
//   }

//   // =========================
//   // 🔍 PRODUCT DETAILS POPUP
//   // =========================
//   openDetails(item: any) {
//     this.selectedProduct = item;
//     this.showDetailsDialog = true;
//   }

//   closeDetails() {
//     this.selectedProduct = null;
//     this.showDetailsDialog = false;
//   }

//   // ⭐⭐⭐ ADDED – VIEW MENU HANDLER
//   viewMenu(item: any) {
//     this.openDetails(item);
//   }

//   // =========================
//   // ✔ PROCEED TO CHECKOUT
//   // =========================
//   goToCheckout() {
//     this.router.navigate(['/checkout']);
//   }
//   goToSignin() {
//   this.router.navigate(['/signin']);
// }
//   goToCreate() {
//   this.router.navigate(['/create-account']);
// }
// skip() {
//   this.createUser = false;
// }

// createAccount() {
//   console.log("Account create clicked");
// }


// // proceedToPay() {
// //   this.router.navigate(['/loading']);
// //      setTimeout(() => {
// //       this.router.navigate(['/payment-success']);
// //    }, 2000);
// // }



// proceedToPay() {

//   const cart = this.cartService.getCartSnapshot();

//   if (!cart || cart.items.length === 0) {
//     alert('Cart is empty');
//     return;
//   }
  
//   // this.cartService.updateCartStatus(
//   //   cart.machineId,
//   //   cart.cartId,
//   //   2 // CHECKED_OUT
//   // );
  

//   // 🔹 Build order payload
//   const orderPayload = {
//     sessionId: cart.sessionId,
//     vmMchId: cart.machineId,
//     cartId: cart.cartId,
//     paidStatus: 1,           // mock success
//     status: 1,               // CREATED
//     paymentReference: 'PAY_' + Date.now(),

//     totalQuantity: cart.items.reduce(
//       (s, i) => s + i.quantity, 0
//     ),

//     totalAmount: cart.items.reduce(
//       (s, i) => s + (i.price * i.quantity), 0
//     ),

//     items: cart.items.map(i => ({
//       itemId: Number(i.product.productId),
//       itemStatus: 1,
//       unitPrice: Number(i.price),
//       totalQuantity: i.quantity,
//       totalAmount: i.price * i.quantity
//     }))
//   };

//   // 🔹 Show loading screen
//   this.router.navigate(['/loading']);

//   // 🔹 Create order
//   this.orderService.createOrder(orderPayload).subscribe({
//     next: (res) => {
//       console.log('✅ Order created:', res);

//       // ⏳ Simulate payment processing delay
//       setTimeout(() => {
//         this.router.navigate(['/payment-success'], {
//           state: { order: res }
//         });
//       }, 2000);
//     },

//     error: (err) => {
//       console.error('❌ Order failed', err);
//       alert('Payment failed. Try again.');
//       this.router.navigate(['/cart']);
//     }
//   });
// }


//   goToDashboard() {
//     this.router.navigate(['/dashboard']);
//   }

// }  
// */

// // import { Component, OnInit } from '@angular/core';
// // import { CartService } from '../services/cart.service';
// // import { Router } from '@angular/router';
// // import { CommonModule } from '@angular/common';
// // import { FormsModule } from '@angular/forms';
// // import { ButtonModule } from 'primeng/button';
// // import { CardModule } from 'primeng/card';
// // import { OrderService } from '../services/order.service';

// // @Component({
// //   selector: 'app-cart',
// //   standalone: true,
// //   imports: [CommonModule, FormsModule, ButtonModule, CardModule],
// //   templateUrl: './cart.component.html',
// //   styleUrls: ['./cart.component.scss']
// // })
// // export class CartComponent implements OnInit {

// //   items: any[] = [];

// //   subTotal = 0;
// //   gstTotal = 0;
// //   grandTotal = 0;
// //   gstRate = 0;

// //   constructor(
// //     private cartService: CartService,
// //     private orderService: OrderService,
// //     private router: Router
// //   ) {}

// //   ngOnInit() {
// //     this.refresh();
// //   }

// //   refresh() {
// //     this.items = this.cartService.getCartItems();

// //     const cart = this.cartService.getCartSnapshot();
// //     if (!cart) return;

// //     this.cartService.getCartTotals(cart.cartId).subscribe(res => {
// //       this.subTotal = res.data.subTotal;
// //       this.gstTotal = res.data.gstTotal;
// //       this.grandTotal = res.data.finalTotal;
// //       this.gstRate = res.data.gstRate;
// //     });
// //   }

// //   increase(slotId: string) {
// //     this.cartService.updateQuantity(slotId, +1);
// //     this.refresh();
// //   }

// //   decrease(slotId: string) {
// //     this.cartService.updateQuantity(slotId, -1);
// //     this.refresh();
// //   }

// //   proceedToPay() {
// //     const cart = this.cartService.getCartSnapshot();
// //     if (!cart || cart.items.length === 0) {
// //       alert('Cart is empty');
// //       return;
// //     }

// //     const orderPayload = {
// //       sessionId: cart.sessionId,
// //       vmMchId: cart.machineId,
// //       cartId: cart.cartId,
// //       paidStatus: 1,
// //       status: 1,
// //       paymentReference: 'PAY_' + Date.now(),
// //       totalQuantity: cart.items.reduce((s, i) => s + i.quantity, 0),
// //       totalAmount: this.grandTotal,
// //       items: cart.items.map(i => ({
// //         itemId: Number(i.product.productId),
// //         itemStatus: 1,
// //         unitPrice: Number(i.price),
// //         totalQuantity: i.quantity,
// //         totalAmount: i.price * i.quantity
// //       }))
// //     };

// //     this.router.navigate(['/loading']);

// //     this.orderService.createOrder(orderPayload).subscribe({
// //       next: res => {
// //         setTimeout(() => {
// //           this.cartService.clear();
// //           this.router.navigate(['/payment-success'], { state: { order: res } });
// //         }, 1500);
// //       },
// //       error: () => {
// //         alert('Payment failed');
// //         this.router.navigate(['/cart']);
// //       }
// //     });
// //   }

// //   goToDashboard() {
// //     this.router.navigate(['/dashboard']);
// //   }
// // }


// import { Component, OnInit } from '@angular/core';
// import { CommonModule } from '@angular/common';
// import { FormsModule } from '@angular/forms';
// import { Router } from '@angular/router';

// import { CardModule } from 'primeng/card';
// import { ButtonModule } from 'primeng/button';
// import { DialogModule } from 'primeng/dialog';

// import { CartService } from '../services/cart.service';
// import { OrderService } from '../services/order.service';

// import { Inject, PLATFORM_ID } from '@angular/core';
// import { isPlatformBrowser } from '@angular/common';


// @Component({
//   selector: 'app-cart',
//   standalone: true,
//   imports: [
//     CommonModule,
//     FormsModule,
//     ButtonModule,
//     CardModule,
//     DialogModule
//   ],
//   templateUrl: './cart.component.html',
//   styleUrls: ['./cart.component.scss']
// })
// export class CartComponent implements OnInit {

//   // =========================
//   // 🔐 SESSION
//   // =========================
//   sessionId!: string;

//   // =========================
//   // 🛒 CART DATA
//   // =========================
//   items: any[] = [];
//   subTotal = 0;
//   gstTotal = 0;
//   grandTotal = 0;
//   gstRate: any;

//   // =========================
//   // 🧾 UI STATE
//   // =========================
//   showDetailsDialog = false;
//   selectedProduct: any = null;
//   // ⭐ Added for checkbox //
//   accountCreated = false;
//   username = '';
//   phone = '';
//   email = '';
//   password = '';  
//   formSubmitted = false;


//   // =========================
//   // 👤 GUEST USER FORM
//   // =========================
//   createUser = false;
//   customerName: string = '';
//   customerEmail: string = '';
//   customerPhone: string = '';

//   customerPassword: string = '';


//   constructor(
//   public cartService: CartService,
//   private orderService: OrderService,
//   private router: Router,
//   @Inject(PLATFORM_ID) private platformId: Object
// ) {}

//   // =========================
//   // 🔁 INIT
//   // =========================
//   // ngOnInit(): void {
//   //   this.initSession();
//   //   this.refresh();
//   // }

//   ngOnInit(): void {
//   this.initSession();

//   const waitForCart = setInterval(() => {
//     const cart = this.cartService.getCartSnapshot();
//     if (cart?.cartId) {
//       this.refresh();
//       clearInterval(waitForCart);
//     }
//   }, 200);
// }


//   private initSession(): void {

//   // 🚫 Prevent SSR crash
//   if (!isPlatformBrowser(this.platformId)) {
//     return;
//   }

//   //let sid = localStorage.getItem('sessionId');
//   let sid = localStorage.getItem('CART_SESSION_ID');


//   if (!sid) {
//     sid = crypto.randomUUID();
//     localStorage.setItem('CART_SESSION_ID', sid);
//   }

//   this.sessionId = sid;
// }


//   // =========================
//   // 🔁 REFRESH CART + TOTALS
//   // =========================
//   refresh(): void {
//     this.items = this.cartService.cartItems || [];

//     const cart = this.cartService.getCartSnapshot();
//     if (!cart) return;

//     this.cartService.getCartTotals(cart.cartId).subscribe({
//       next: (res) => {
//         this.subTotal = res.subTotal;
//         this.gstTotal = res.gstAmount;
//         this.grandTotal = res.totalAmount;
//         this.gstRate = res.gstRate;
//       },
//       error: (err) => {
//         console.error('❌ Failed to load cart totals', err);
//       }
//     });
//   }

//   // =========================
//   // ➕ INCREASE QTY
//   // =========================
//   // increase(slotId: string): void {
//   //   this.cartService.updateQuantity?.(slotId, +1);
//   //   this.refresh();
//   // }
//   increase(slotId: string): void {
//   this.cartService.updateQuantity(slotId, +1);

//   setTimeout(() => {
//     this.refresh();
//   }, 200);
// }


//   // =========================
//   // ➖ DECREASE QTY
//   // =========================
//   decrease(slotId: string): void {
//     this.cartService.updateQuantity?.(slotId, -1);
//     this.refresh();
//   }

//   // =========================
//   // ✍ DIRECT QUANTITY INPUT
//   // =========================
//   setQuantity(slotId: string, value: number): void {
//     const qty = Math.max(1, Number(value) || 1);
//     const item = this.items.find(i => i.slotId === slotId);
//     if (!item) return;

//     const diff = qty - item.quantity;
//     if (diff !== 0) {
//       this.cartService.updateQuantity?.(slotId, diff);
//     }

//     this.refresh();
//   }

//   onQuantityInput(slotId: string, event: any): void {
//     if (event.target.value !== '') {
//       this.setQuantity(slotId, Number(event.target.value));
//     }
//   }

//   onQuantityBlur(slotId: string, event: any): void {
//     const value = Number(event.target.value);
//     if (!value || value < 1) {
//       this.setQuantity(slotId, 1);
//     }
//   }

//   // =========================
//   // 🔍 PRODUCT DETAILS
//   // =========================
//   openDetails(item: any): void {
//     this.selectedProduct = item;
//     this.showDetailsDialog = true;
//   }

//   closeDetails(): void {
//     this.selectedProduct = null;
//     this.showDetailsDialog = false;
//   }

//   // =========================
//   // 👤 CREATE GUEST ACCOUNT
//   // =========================
// //  createAccount(): void {

// //   this.formSubmitted = true;

// //   // ✅ Validation
// //   const phoneValid = /^[0-9]{10}$/.test(this.customerPhone);
// //   const emailValid = /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.customerEmail);

// //   if (
// //     !this.customerName ||
// //     !phoneValid ||
// //     !emailValid ||
// //     !this.customerPassword
// //   ) {
// //     return;
// //   }

// //   console.log('Form values:', {
// //     name: this.customerName,
// //     email: this.customerEmail,
// //     phone: this.customerPhone,
// //     password: this.customerPassword
// //   });

// //   const payload = {
// //     name: this.customerName,
// //     email: this.customerEmail,
// //     phone: this.customerPhone,
// //     password: this.customerPassword,
// //     sessionId: this.sessionId
// //   };

// //   // ✅ API CALL (UNCHANGED)
// //   this.cartService.registerGuestCustomer(payload).subscribe({
// //     next: () => {

// //       console.log('✅ Customer saved successfully');

// //       // 🎉 SHOW SUCCESS MESSAGE FIRST
// //       this.accountCreated = true;

// //       // 🧹 Clear form fields
// //       this.customerName = '';
// //       this.customerEmail = '';
// //       this.customerPhone = '';
// //       this.customerPassword = '';
// //       this.formSubmitted = false;

// //       // ⏳ Wait before hiding form so message is visible
// //       setTimeout(() => {
// //         this.createUser = false;      // hide form AFTER message
// //         this.accountCreated = false;  // hide success message
// //       }, 3000);
// //     },

// //     error: (err) => {
// //       console.error('❌ Save failed', err);
// //       alert(err.error?.message || 'Registration failed');
// //     }
// //   });
// // }


// //   skip(): void {
// //     this.createUser = false;
// //   }
// removeItem(item: any): void {
//   const itemId = item.product.productId;

//   this.cartService.removeItem(itemId)?.subscribe({
//     next: () => {
//       this.refresh();
//     },
//     error: err => {
//       console.error('❌ Failed to remove item', err);
//     }
//   });
// }

//   // =========================
//   // 💳 PROCEED TO PAYMENT
//   // =========================
//   proceedToPay(): void {

//     const cart = this.cartService.getCartSnapshot();

//     if (!cart || cart.items.length === 0) {
//       alert('Cart is empty');
//       return;
//     }

//     const orderPayload = {
//       sessionId: this.sessionId,
//       vmMchId: cart.machineId,
//       cartId: cart.cartId,
//       paidStatus: 1,
//       status: 1,
//       paymentReference: 'PAY_' + Date.now(),

//       totalQuantity: cart.items.reduce(
//         (s, i) => s + i.quantity, 0
//       ),

//       totalAmount: cart.items.reduce(
//       (s, i) => s + (i.price * i.quantity), 0
//        ),
//       // totalAmount: this.grandTotal,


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
//       next: (res) => {
//         setTimeout(() => {
//           this.router.navigate(['/payment-success'], {
//             state: { order: res }
//           });
//         }, 2000);
//       },
//       error: (err) => {
//         console.error('❌ Order failed', err);
//         alert('Payment failed. Try again.');
//         this.router.navigate(['/cart']);
//       }
//     });
//   }

//   // =========================
//   // 🔀 NAVIGATION
//   // =========================
//   goToDashboard(): void {
//     this.router.navigate(['/dashboard']);
//   }

//   goToCheckout(): void {
//     this.router.navigate(['/checkout']);
//   }

//   goToSignin(): void {
//     this.router.navigate(['/signin']);
//   }

//   goToCreate(): void {
//     this.router.navigate(['/create-account']);
//   }
// }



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
  username = '';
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

  let sid = localStorage.getItem('sessionId');

  if (!sid) {
    sid = crypto.randomUUID();
    localStorage.setItem('sessionId', sid);
  }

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