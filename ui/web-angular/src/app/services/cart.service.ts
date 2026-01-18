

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
        quantity: qty   // 🔥 SEND ONLY INCREMENT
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

