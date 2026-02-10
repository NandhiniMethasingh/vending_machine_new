// import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
// import { HttpClient } from '@angular/common/http';
// import { BehaviorSubject } from 'rxjs';
// import { isPlatformBrowser } from '@angular/common';
// import { SelectedItem } from '../models/product.model';

// @Injectable({ providedIn: 'root' })
// export class CartService {

//   private readonly BASE_URL = 'http://localhost:8080/api/v1';

//   cartItems: SelectedItem[] = [];
//   items$ = new BehaviorSubject<SelectedItem[]>([]);

//   private sessionId: string | null = null;
//   private cartCreated = false;
//   private isBrowser = false;

//   private machineId!: number;
//   private cartId: number | null = null;
//   private cartCreating = false;


//   constructor(
//     private http: HttpClient,
//     @Inject(PLATFORM_ID) private platformId: Object
//   ) {
//     this.isBrowser = isPlatformBrowser(this.platformId);
//     if (this.isBrowser) {
//       this.sessionId = localStorage.getItem('CART_SESSION_ID');
//     }
//   }

//   /* ================= MACHINE ================= */

//   setMachine(machineId: number) {
//     this.machineId = machineId;
//   }

//   /* ================= SNAPSHOT ================= */

//   getCartSnapshot() {
//     //if (!this.sessionId || !this.machineId || !this.cartId) return null;
//     if (!this.sessionId || !this.cartId) return null;

//     return {
//       sessionId: this.sessionId,
//       machineId: this.machineId,
//       cartId: this.cartId,
//       items: this.cartItems
//     };
//   }

//   /* ================= LOAD EXISTING CART ================= */

//   loadExistingCart(machineId: number) {
//     if (!this.sessionId) {
//       this.cartCreated = false;
//       return;
//     }

//     this.http.get<any>(`${this.BASE_URL}/cart`, {
//       params: {
//         sessionId: this.sessionId,
//         vmMchId: machineId
//       }
//     }).subscribe({
//       next: (res) => {
//         if (res?.data?.cartId) {
//           this.cartId = res.data.cartId;
//           this.cartCreated = true;
//         } else {
//           this.clear();
//         }
//       },
//       error: () => this.clear()
//     });
//   }

//   /* ================= CREATE CART ================= */

//  private createCartIfNeeded(machineId: number, cb: () => void) {
//   if (this.cartCreated || this.cartCreating) {
//     cb();
//     return;
//   }

//   this.cartCreating = true;

//   this.http.post<any>(`${this.BASE_URL}/cart/create`, { machineId })
//     .subscribe({
//       next: res => {
//         this.sessionId = res.data.sessionId;
//         this.cartId = res.data.cartId;
//         this.cartCreated = true;
//         this.cartCreating = false;

//         localStorage.setItem('CART_SESSION_ID', this.sessionId!);
//         cb();
//       },
//       error: err => {
//         console.error('❌ Cart creation failed', err);
//         this.cartCreating = false;
//       }
//     });
// }


//   /* ================= ADD TO CART ================= */


//   /* ================= ADD TO CART ================= */

//   addToCart(item: SelectedItem, machineId: number) {
//    const qty = Number(item.quantity) || 1;

//    const existing = this.cartItems.find(x => x.slotId === item.slotId);
//    if (existing) {
//      existing.quantity += qty;
//    } else {
//      this.cartItems.push({ ...item, quantity: qty });
//    }

//    this.items$.next([...this.cartItems]);

//    this.createCartIfNeeded(machineId, () => {
//      this.http.post(`${this.BASE_URL}/cart/items`, {
//        sessionId: this.sessionId,
//        cartId: this.cartId,
//        vmMchId: machineId,
//        items: [
//          {
//            itemId: item.product.productId,
//                       quantity: qty
//          }
//        ]
//      }).subscribe({
//        next: res => {
//          console.log('✅ Add to cart response:', res);
//        },
//        error: err => console.error('❌ Add to cart failed', err)
//      });
//    });
//  }
 

//   //  addToCart(item: SelectedItem, machineId: number) {
//   //   const qty = Number(item.quantity) || 1;

//   //    const existing = this.cartItems.find(x => x.slotId === item.slotId);
//   //    if (existing) existing.quantity += qty;
//   //    else this.cartItems.push({ ...item, quantity: qty });

//   //    this.items$.next([...this.cartItems]);

//   //    this.createCartIfNeeded(machineId, () => {
//   //      this.http.post(`${this.BASE_URL}/cart/items`, {
//   //        sessionId: this.sessionId,
//   //        items: [{ itemId: item.product.productId, quantity: qty }]
//   //      }).subscribe();
//   //    });
//   //  }
        
//   /* ================= UPDATE QUANTITY ================= */

//   /* ================= UPDATE QUANTITY ================= */

// updateQuantity(slotId: string, diff: number) {
//   const item = this.cartItems.find(i => i.slotId === slotId);
//   if (!item || !this.sessionId || !this.cartId) return;

//   this.http.post(`${this.BASE_URL}/cart/items/update`, {
//     sessionId: this.sessionId,
//     cartId: this.cartId,
//     vmMchId: this.machineId,
//     items: [
//       {
//         itemId: item.product.productId,
//         quantity: diff
//       }
//     ]
//   }).subscribe({
//     next: () => {
//       item.quantity += diff;

//       if (item.quantity <= 0) {
//         this.cartItems = this.cartItems.filter(
//           i => i.slotId !== slotId
//         );
//       }

//       this.items$.next([...this.cartItems]);
//     },
//     error: err => {
//       console.error('❌ Quantity update failed', err);
//     }
//   });
// }


// //   updateQuantity(slotId: string, diff: number) {
// //   const item = this.cartItems.find(i => i.slotId === slotId);
// //   if (!item || !this.sessionId) return;

// //   this.http.post(`${this.BASE_URL}/cart/items/update`, {
// //     sessionId: this.sessionId,
// //     items: [{ itemId: item.product.productId, quantity: diff }]
// //   }).subscribe({
// //     next: () => {
// //       item.quantity += diff;

// //       if (item.quantity <= 0) {
// //         this.cartItems = this.cartItems.filter(
// //           i => i.slotId !== slotId
// //         );
// //       }

// //       this.items$.next([...this.cartItems]);
// //     },
// //     error: err => {
// //       console.error('❌ Quantity update failed', err);
// //     }
// //   });
// // }

//   /* ================= REMOVE ITEM ================= */

//   removeItem(itemId: number) {
//   if (!this.sessionId) return;

//   return this.http.delete(
//     `${this.BASE_URL}/cart/item/${itemId}`,
//     { params: { sessionId: this.sessionId } }
//   );
// }

//   /* ================= TOTALS ================= */

//   getCartTotals(cartId: number) {
//     return this.http.get<any>(`${this.BASE_URL}/cart/${cartId}/totals`);
//   }

//   getTotal(): number {
//     return this.cartItems.reduce(
//       (sum, i) => sum + Number(i.price) * Number(i.quantity || 0),
//       0
//     );
//   }

//   /* ================= CLEAR CART ================= */

//   clear() {
//     this.cartItems = [];
//     this.items$.next([]);
//     localStorage.removeItem('CART_SESSION_ID');
//     this.sessionId = null;
//     this.cartId = null;
//     this.cartCreated = false;
//   }

//   /* ================= AUTH ================= */

//   login(payload: { email: string; password: string }) {
//     return this.http.post<any>(`${this.BASE_URL}/guest/login`, payload);
//   }

//   registerGuestCustomer(payload: {
//     name: string;
//     email: string;
//     phone: string;
//     password?: string;
//     sessionId?: string | null;
//   }) {
//     return this.http.post<any>(
//       `${this.BASE_URL}/guest/customer`,
//       payload
//     );
//   }

// //   refreshTotals(cartId: number) {
// //   return this.http.get<any>(`${this.BASE_URL}/cart/${cartId}/totals`);
// // }

// }



import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject } from 'rxjs';
import { isPlatformBrowser } from '@angular/common';
import { SelectedItem } from '../models/product.model';

@Injectable({ providedIn: 'root' })
export class CartService {

  // 🔑 Backend base URL
  private readonly BASE_URL = 'http://localhost:8080/api/v1';

  cartItems: SelectedItem[] = [];
  items$ = new BehaviorSubject<SelectedItem[]>([]);

  private sessionId: string | null = null;
  private cartCreated = false;
  private isBrowser = false;

  private machineId!: number;
  private cartId: number | null = null;
  private cartSubject = new BehaviorSubject<any>(this.getCartSnapshot());
  cart$ = this.cartSubject.asObservable();

  constructor(
    private http: HttpClient,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {
    this.isBrowser = isPlatformBrowser(this.platformId);

    if (this.isBrowser) {
      // ✅ Only load sessionId, DO NOT assume cart is valid
      this.sessionId = localStorage.getItem('CART_SESSION_ID');
    }
  }
  /* ================= AUTH ================= */

// login(payload: { email: string; password: string }) {
//   return this.http.post<{
//     data: string; // JWT token
//     message?: string;
//   }>(`${this.BASE_URL}/auth/login`, payload);
// }
login(payload: { email: string; password: string }) {
  return this.http.post<any>(
    `${this.BASE_URL}/guest/login`,
    payload
  );
}



  /* ================= MACHINE / CART ================= */

  setMachine(machineId: number) {
    this.machineId = machineId;
  }

  setCartId(cartId: number) {
    this.cartId = cartId;
  }

  getMachine() {
    return this.machineId;
  }

  /* ================= SESSION INVALIDATION ================= */

  private invalidateSession() {
    this.cartCreated = false;
    this.cartId = null;

    if (this.isBrowser) {
      localStorage.removeItem('CART_SESSION_ID');
    }

    this.sessionId = null;
  }

  /* ================= CART SNAPSHOT ================= */

  getCartSnapshot() {
    if (!this.sessionId || !this.machineId || !this.cartId) {
      return null;
    }

    return {
      sessionId: this.sessionId,
      machineId: this.machineId,
      cartId: this.cartId,
      items: this.cartItems
    };
  }

  /* ================= LOAD EXISTING CART ================= */

  loadExistingCart(machineId: number) {
    if (!this.sessionId) {
      this.cartCreated = false;
      return;
    }

    this.http.get<any>(`${this.BASE_URL}/cart`, {
      params: {
        sessionId: this.sessionId,
        vmMchId: machineId
      }
    }).subscribe(res => {

      console.log('Existing cart response:', res);

      if (res?.data?.cartId) {
        // ✅ ACTIVE CART → reuse session
        this.cartId = res.data.cartId;
        this.cartCreated = true;
        console.log('Existing cart loaded:', this.cartId);
      } else {
        // ❌ EXPIRED / ABANDONED
        console.log('Cart expired or not found, invalidating session');
        this.invalidateSession();
      }

    }, err => {
      console.error('❌ Failed to load cart, invalidating session', err);
      this.invalidateSession();
    });
  }

  /* ================= CREATE CART ================= */

  private createCartIfNeeded(machineId: number, cb: () => void) {
    console.log('createCartIfNeeded called');

    // ✅ Create cart ONLY if no active cart exists
    if (this.cartCreated && this.sessionId && this.cartId) {
      cb();
      return;
    }

    this.http
      .post<any>(`${this.BASE_URL}/cart/create`, { machineId })
      .subscribe(res => {
        this.sessionId = res.data.sessionId;
        this.cartId = res.data.cartId;
        this.cartCreated = true;

        if (this.isBrowser) {
          localStorage.setItem('CART_SESSION_ID', this.sessionId!);
        }

        cb();
      });
  }

  /* ================= ADD TO CART ================= */

  addToCart(item: SelectedItem, machineId: number) {

    const qty = item.quantity ? Number(item.quantity) : 1;

    const existing = this.cartItems.find(x => x.slotId === item.slotId);

    if (existing) {
      existing.quantity += qty;
    } else {
      this.cartItems.push({ ...item, quantity: qty });
    }

    this.items$.next([...this.cartItems]);

    this.createCartIfNeeded(machineId, () => {
      this.http.post(`${this.BASE_URL}/cart/items`, {
        sessionId: this.sessionId,
        items: [{
          itemId: item.product.productId,
          quantity: qty   // 🔥 INCREMENT ONLY (backend handles absolute)
        }]
      }).subscribe();
    });
  }

  /* ================= UPDATE QUANTITY ================= */

  updateQuantity(slotId: string, change: number) {
  const item = this.cartItems.find(x => x.slotId === slotId);
  if (!item || !this.sessionId) return;

  // update local UI first
  item.quantity += change;

  if (item.quantity <= 0) {
    this.cartItems = this.cartItems.filter(x => x.slotId !== slotId);
  }

  this.items$.next([...this.cartItems]);

  // 🔥 SEND DELTA ONLY
  this.http.post(`${this.BASE_URL}/cart/items/update`, {
    sessionId: this.sessionId,
    items: [{
      itemId: item.product.productId,
      quantity: change   // ✅ THIS IS THE FIX
    }]
  }).subscribe();
}

  updateCartStatus(machineId: number, cartId: number, status: number) {
    if (!this.sessionId) return;

    this.http.put(`${this.BASE_URL}/cart/status`, {
      sessionId: this.sessionId,
      machineId: machineId,
      cartId: cartId,
      status: status
    }).subscribe();
  }

  getCartItemsFromServer(machineId: number, cartId: number) {
    if (!this.sessionId) return;

    return this.http.get<any>(`${this.BASE_URL}/cart`, {
      params: {
        sessionId: this.sessionId,
        vmMchId: machineId,
        cartId: cartId
      }
    });
  }

  getCartTotals(cartId: number) {
  return this.http.get<any>(
    `${this.BASE_URL}/cart/${cartId}/totals`
  );
}


  /* ================= HELPERS ================= */

  getCartItems() {
    return this.cartItems;
  }

  clear() {
    this.cartItems = [];
    this.items$.next(this.cartItems);
    this.invalidateSession();
  }

  getTotal() {
    return this.cartItems.reduce(
      (sum, i) => sum + Number(i.price) * Number(i.quantity || 0),
      0
    );
  }
  /* ================= GUEST REGISTRATION ================= */

  registerGuestCustomer(payload: {
    name: string;
    email: string;
    phone: string;
    sessionId?: string | null;
  }) {
    return this.http.post<any>(
      `${this.BASE_URL}/guest/customer`,
      payload
    );
  }
removeItem(slotId: string) {
  const cart = this.getCartSnapshot();
  if (!cart) return;

  // Call backend API to remove item from cart
  return this.http.delete(`${this.BASE_URL}/cart/item/${slotId}`);
}


}
