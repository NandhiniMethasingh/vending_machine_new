

// import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
// import { HttpClient } from '@angular/common/http';
// import { BehaviorSubject } from 'rxjs';
// import { isPlatformBrowser } from '@angular/common';
// import { SelectedItem } from '../models/product.model';

// @Injectable({ providedIn: 'root' })
// export class CartService {

//   // 🔑 Backend base URL
//   private readonly BASE_URL = 'http://localhost:8080/api/v1';

//   cartItems: SelectedItem[] = [];
//   items$ = new BehaviorSubject<SelectedItem[]>([]);

//   private sessionId: string | null = null;
//   private cartCreated = false;
//   private isBrowser = false;
//   private machineId: number | null = null;
//   private cartId: number | null = null;


//   constructor(
//     private http: HttpClient,
//     @Inject(PLATFORM_ID) private platformId: Object
//   ) {
//     this.isBrowser = isPlatformBrowser(this.platformId);

//     if (this.isBrowser) {
//       this.sessionId = localStorage.getItem('CART_SESSION_ID');
//       this.cartCreated = !!this.sessionId;
//     }
//   }

//     setMachine(machineId: number) {
//     this.machineId = machineId;
//   }

//   setCartId(cartId: number) {
//     this.cartId = cartId;
//   }

//   /* ================= CART SNAPSHOT ================= */

//   getCartSnapshot() {
//     if (!this.sessionId || !this.machineId || !this.cartId) {
//       return null;
//     }

//     return {
//       sessionId: this.sessionId,
//       machineId: this.machineId,
//       cartId: this.cartId,
//       items: this.cartItems
//     };
//   }

//   /* ================= CREATE CART ================= */

//   private createCartIfNeeded(machineId: number, cb: () => void) {
//     console.log('createCartIfNeeded called');
//     if (this.cartCreated && this.sessionId) {
//       cb();
//       return;
//     }

//     this.http
//       .post<any>(`${this.BASE_URL}/cart/create`, { machineId })
//       .subscribe(res => {
//         this.sessionId = res.data.sessionId;
//         this.cartCreated = true;

//         if (this.isBrowser) {
//           localStorage.setItem('CART_SESSION_ID', this.sessionId!);
//         }

//         cb();
//       });
//   }

//   /* ================= ADD TO CART ================= */
// addToCart(item: SelectedItem, machineId: number) {

//   const qty = item.quantity ? Number(item.quantity) : 1;

//   const existing = this.cartItems.find(x => x.slotId === item.slotId);

//   if (existing) {
//     existing.quantity += qty;
//   } else {
//     this.cartItems.push({ ...item, quantity: qty });
//   }

//   this.items$.next([...this.cartItems]);

//   this.createCartIfNeeded(machineId, () => {
//     this.http.post(`${this.BASE_URL}/cart/items`, {
//       sessionId: this.sessionId,
//       items: [{
//         itemId: item.product.productId,
//         quantity: qty   // 🔥 SEND ONLY INCREMENT
//       }]
//     }).subscribe();
//   });
// }



//   /* ================= UPDATE QTY ================= */

//   updateQuantity(slotId: string, change: number) {
//     const item = this.cartItems.find(x => x.slotId === slotId);
//     if (!item || !this.sessionId) return;

//     item.quantity += change;

//     if (item.quantity <= 0) {
//       this.cartItems = this.cartItems.filter(x => x.slotId !== slotId);
//     }

//     this.items$.next(this.cartItems);

//     this.http.post(`${this.BASE_URL}/cart/items`, {
//       sessionId: this.sessionId,
//       items: [{
//         itemId: item.product.productId,
//         quantity: item.quantity
//       }]
//     }).subscribe();
//   }

//   loadExistingCart(machineId: number) {
//   if (!this.sessionId) return;

//   this.http.get<any>(`${this.BASE_URL}/cart`, {
//     params: {
//       sessionId: this.sessionId,
//       vmMchId: machineId
//     }
//   }).subscribe(res => {
//     console.log('Existing cart response:', res);

//     if (res?.data?.cartId) {
//       this.cartId = res.data.cartId;
//       this.cartCreated = true;

//       console.log('Existing cart loaded:', this.cartId);
//     } else {
//       console.log('No active cart found, new cart will be created');
//       this.cartCreated = false;
//       this.cartId = null;
//     }

//   }, err => {
//     console.error('❌ Failed to load cart', err);
//   });
// }


//   /* ================= HELPERS ================= */

//   getCartItems() {
//     return this.cartItems;
//   }

//   clear() {
//     this.cartItems = [];
//     this.items$.next(this.cartItems);

//     if (this.isBrowser) {
//       localStorage.removeItem('CART_SESSION_ID');
//     }

//     this.sessionId = null;
//     this.cartCreated = false;
//   }

//   getTotal() {
//     return this.cartItems.reduce(
//       (sum, i) => sum + Number(i.price) * Number(i.quantity || 0),
//       0
//     );
//   }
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



// import { Injectable } from '@angular/core';
// import { HttpClient } from '@angular/common/http';
// import { BehaviorSubject } from 'rxjs';
// import { SelectedItem } from '../models/product.model';

// @Injectable({ providedIn: 'root' })
// export class CartService {

//   private readonly BASE_URL = 'http://172.16.211.18:8080/api/v1';

//   cartItems: SelectedItem[] = [];
//   items$ = new BehaviorSubject<SelectedItem[]>([]);

//   private sessionId: string | null = null;
//   private cartId: number | null = null;
//   private machineId!: number;

//   constructor(private http: HttpClient) {
//     this.sessionId = localStorage.getItem('CART_SESSION_ID');
//   }

//   /* ================= MACHINE ================= */
//   setMachine(machineId: number) {
//     this.machineId = machineId;
//   }

//   getMachine() {
//     return this.machineId;
//   }

//   /* ================= SNAPSHOT ================= */
//   getCartSnapshot() {
//     if (!this.sessionId || !this.cartId) return null;
//     return {
//       sessionId: this.sessionId,
//       cartId: this.cartId,
//       machineId: this.machineId,
//       items: this.cartItems
//     };
//   }

//   /* ================= LOAD EXISTING CART ================= */
//   loadExistingCart(machineId: number) {
//     if (!this.sessionId) return;

//     this.http.get<any>(`${this.BASE_URL}/cart`, {
//       params: { sessionId: this.sessionId, vmMchId: machineId }
//     }).subscribe(res => {
//       if (res?.data?.cartId) {
//         this.cartId = res.data.cartId;
//       } else {
//         localStorage.removeItem('CART_SESSION_ID');
//         this.sessionId = null;
//       }
//     });
//   }

//   /* ================= CREATE CART ================= */
//   private createCartIfNeeded(cb: () => void) {
//     if (this.cartId) {
//       cb();
//       return;
//     }

//     this.http.post<any>(`${this.BASE_URL}/cart/create`, {
//       machineId: this.machineId
//     }).subscribe(res => {
//       this.sessionId = res.data.sessionId;
//       this.cartId = res.data.cartId;
//       localStorage.setItem('CART_SESSION_ID', this.sessionId!);
//       cb();
//     });
//   }

//   /* ================= ADD TO CART ================= */
//   addToCart(item: SelectedItem, machineId: number) {
//     const qty = Number(item.quantity) || 1;

//     const existing = this.cartItems.find(x => x.slotId === item.slotId);
//     if (existing) {
//       existing.quantity += qty;
//     } else {
//       this.cartItems.push({ ...item, quantity: qty });
//     }

//     this.items$.next([...this.cartItems]);

//     this.createCartIfNeeded(() => {
//       this.http.post(`${this.BASE_URL}/cart/items`, {
//         sessionId: this.sessionId,
//         items: [{
//           itemId: Number(item.product.productId),
//           quantity: qty
//         }]
//       }).subscribe();
//     });
//   }

//   /* ================= UPDATE QTY (CART PAGE ONLY) ================= */
//   updateQuantity(slotId: string, diff: number) {
//     const item = this.cartItems.find(i => i.slotId === slotId);
//     if (!item) return;

//     item.quantity += diff;

//     if (item.quantity <= 0) {
//       this.cartItems = this.cartItems.filter(i => i.slotId !== slotId);
//     }

//     this.items$.next([...this.cartItems]);

//     this.http.post(`${this.BASE_URL}/cart/items`, {
//       sessionId: this.sessionId,
//       items: [{
//         itemId: Number(item.product.productId),
//         quantity: item.quantity
//       }]
//     }).subscribe();
//   }

//   /* ================= TOTALS ================= */
//   getCartTotals(cartId: number) {
//     return this.http.get<any>(`${this.BASE_URL}/cart/${cartId}/totals`);
//   }

//   /* ================= HELPERS ================= */
//   getCartItems() {
//     return this.cartItems;
//   }

//   clear() {
//     this.cartItems = [];
//     this.items$.next([]);
//     localStorage.removeItem('CART_SESSION_ID');
//     this.sessionId = null;
//     this.cartId = null;
//   }

//   //   getTotal() {
//   //   return this.cartItems.reduce(
//   //     (sum, i) => sum + Number(i.price) * Number(i.quantity || 0),
//   //     0
//   //   );
//   // }
// }
