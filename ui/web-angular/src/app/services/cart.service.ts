// import { Injectable } from '@angular/core';
// import { SelectedItem } from '../models/product.model';
// import { BehaviorSubject } from 'rxjs';
// import { map } from 'rxjs/operators';

// @Injectable({
//   providedIn: 'root'
// })
// export class CartService {

//   cartItems: SelectedItem[] = [];

//   // 🟢 observable stream for dashboard total auto-update
//   items$ = new BehaviorSubject<SelectedItem[]>([]);

//   // ⭐ NEW — live total observable (optional but useful)
//   total$ = this.items$.pipe(
//     map(items =>
//       items.reduce(
//         (sum, i) => sum + (Number(i.price) || 0) * (i.quantity || 0),
//         0
//       )
//     )
//   );

//   addToCart(item: SelectedItem) {
//     const existing = this.cartItems.find(x => x.slotId === item.slotId);

//     const incomingQty =
//       (item.quantity && Number(item.quantity))
//         ? Number(item.quantity)
//         : 1;

//     if (existing) {
//       existing.quantity += incomingQty;
//     } else {
//       this.cartItems.push({
//         ...item,
//         quantity: incomingQty
//       });
//     }

//     // 🟢 notify subscribers
//     this.items$.next(this.cartItems);
//   }

//   getCartItems() {
//     return this.cartItems;
//   }

//   updateQuantity(slotId: string, change: number) {
//     const item = this.cartItems.find(x => x.slotId === slotId);

//     if (!item) return;

//     item.quantity += change;

//     if (item.quantity <= 0) {
//       this.cartItems = this.cartItems.filter(x => x.slotId !== slotId);
//     }

//     // ⭐⭐ NEW — emit AFTER mutation
//     this.items$.next(this.cartItems);
//   }

//   getTotal() {
//     return this.cartItems.reduce(
//       (sum, i) => sum + (Number(i.price) || 0) * (i.quantity || 0),
//       0
//     );
//   }

//   clear() {
//     this.cartItems = [];

//     // 🟢 notify subscribers
//     this.items$.next(this.cartItems);
//   }
// }


// import { Injectable } from '@angular/core';
// import { SelectedItem } from '../models/product.model';
// import { BehaviorSubject } from 'rxjs';
// import { map } from 'rxjs/operators';
// import { HttpClient } from '@angular/common/http';

// @Injectable({
//   providedIn: 'root'
// })
// export class CartService {
//   private BASE_URL = "http://localhost:8080/api/v1";

//   cartItems: SelectedItem[] = [];

//   items$ = new BehaviorSubject<SelectedItem[]>([]);

//   getCartItems() {
//     return this.cartItems;
//   }

//   total$ = this.items$.pipe(
//     map(items =>
//       items.reduce(
//         (sum, i) => sum + (Number(i.price) || 0) * (i.quantity || 0),
//         0
//       )
//     )
//   );

//   // ⭐ BACKEND STATE
//   private sessionId: string | null = null;
//   private cartCreated = false;

//   constructor(private http: HttpClient) {}

//   // 🔑 CREATE CART (once)
//   private createCartIfNeeded(machineId: number, cb: () => void) {
//     if (this.cartCreated && this.sessionId) {
//       cb();
//       return;
//     }

//     this.http.post<any>('/cart/create', {
//       machineId
//     }).subscribe(res => {
//       this.sessionId = res.data.sessionId;
//       this.cartCreated = true;
//       cb();
//     });
//   }

//   // ✅ ADD TO CART (UI + BACKEND)
//   addToCart(item: SelectedItem, machineId: number) {

//     // ---- UI FIRST (unchanged logic)
//     const existing = this.cartItems.find(x => x.slotId === item.slotId);
//     const incomingQty = item.quantity ? Number(item.quantity) : 1;

//     if (existing) {
//       existing.quantity += incomingQty;
//     } else {
//       this.cartItems.push({ ...item, quantity: incomingQty });
//     }

//     this.items$.next(this.cartItems);

//     // ---- BACKEND SYNC
//     this.createCartIfNeeded(machineId, () => {
//       this.http.post<any>('/cart/items', {
//         sessionId: this.sessionId,
//         items: [{
//           itemId: item.product.productId,
//           quantity: incomingQty
//         }]
//       }).subscribe();
//     });
//   }

//   // ✅ UPDATE QUANTITY
//   updateQuantity(slotId: string, change: number) {
//     const item = this.cartItems.find(x => x.slotId === slotId);
//     if (!item) return;

//     item.quantity += change;

//     if (item.quantity <= 0) {
//       this.cartItems = this.cartItems.filter(x => x.slotId !== slotId);
//     }

//     this.items$.next(this.cartItems);

//     // ---- BACKEND SYNC
//     if (!this.sessionId) return;

//     this.http.post<any>('/cart/items', {
//       sessionId: this.sessionId,
//       items: [{
//         itemId: item.product.productId,
//         quantity: item.quantity
//       }]
//     }).subscribe();
//   }

//   // ✅ CLEAR CART (UI + BACKEND optional)
//   clear() {
//     this.cartItems = [];
//     this.items$.next(this.cartItems);
//   }

//   getTotal() {
//     return this.cartItems.reduce(
//       (sum, i) => sum + (Number(i.price) || 0) * (i.quantity || 0),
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

  constructor(
    private http: HttpClient,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {
    this.isBrowser = isPlatformBrowser(this.platformId);

    if (this.isBrowser) {
      this.sessionId = localStorage.getItem('CART_SESSION_ID');
      this.cartCreated = !!this.sessionId;
    }
  }

  /* ================= CREATE CART ================= */

  private createCartIfNeeded(machineId: number, cb: () => void) {
    console.log('createCartIfNeeded called');
    if (this.cartCreated && this.sessionId) {
      cb();
      return;
    }

    this.http
      .post<any>(`${this.BASE_URL}/cart/create`, { machineId })
      .subscribe(res => {
        this.sessionId = res.data.sessionId;
        this.cartCreated = true;

        if (this.isBrowser) {
          localStorage.setItem('CART_SESSION_ID', this.sessionId!);
        }

        cb();
      });
  }

  /* ================= ADD TO CART ================= */

  addToCart(item: SelectedItem, machineId: number) {

    const existing = this.cartItems.find(x => x.slotId === item.slotId);
    const qty = item.quantity ? Number(item.quantity) : 1;

    if (existing) existing.quantity += qty;
    else this.cartItems.push({ ...item, quantity: qty });

    this.items$.next(this.cartItems);

    this.createCartIfNeeded(machineId, () => {
      this.http.post(`${this.BASE_URL}/cart/items`, {
        sessionId: this.sessionId,
        items: [{
          itemId: item.product.productId,
          quantity: qty
        }]
      }).subscribe();
    });
  }

  /* ================= UPDATE QTY ================= */

  updateQuantity(slotId: string, change: number) {
    const item = this.cartItems.find(x => x.slotId === slotId);
    if (!item || !this.sessionId) return;

    item.quantity += change;

    if (item.quantity <= 0) {
      this.cartItems = this.cartItems.filter(x => x.slotId !== slotId);
    }

    this.items$.next(this.cartItems);

    this.http.post(`${this.BASE_URL}/cart/items`, {
      sessionId: this.sessionId,
      items: [{
        itemId: item.product.productId,
        quantity: item.quantity
      }]
    }).subscribe();
  }

  /* ================= HELPERS ================= */

  getCartItems() {
    return this.cartItems;
  }

  clear() {
    this.cartItems = [];
    this.items$.next(this.cartItems);

    if (this.isBrowser) {
      localStorage.removeItem('CART_SESSION_ID');
    }

    this.sessionId = null;
    this.cartCreated = false;
  }

  getTotal() {
    return this.cartItems.reduce(
      (sum, i) => sum + Number(i.price) * Number(i.quantity || 0),
      0
    );
  }
}

