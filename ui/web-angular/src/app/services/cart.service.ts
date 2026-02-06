import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject } from 'rxjs';
import { isPlatformBrowser } from '@angular/common';
import { SelectedItem } from '../models/product.model';

@Injectable({ providedIn: 'root' })
export class CartService {

  private readonly BASE_URL = 'http://localhost:8080/api/v1';

  cartItems: SelectedItem[] = [];
  items$ = new BehaviorSubject<SelectedItem[]>([]);

  private sessionId: string | null = null;
  private cartCreated = false;
  private isBrowser = false;

  private machineId!: number;
  private cartId: number | null = null;

  constructor(
    private http: HttpClient,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {
    this.isBrowser = isPlatformBrowser(this.platformId);
    if (this.isBrowser) {
      this.sessionId = localStorage.getItem('CART_SESSION_ID');
    }
  }

  setMachine(machineId: number) {
    this.machineId = machineId;
  }

  getCartSnapshot() {
    if (!this.sessionId || !this.machineId || !this.cartId) return null;
    return {
      sessionId: this.sessionId,
      machineId: this.machineId,
      cartId: this.cartId,
      items: this.cartItems
    };
  }

  private createCartIfNeeded(machineId: number, cb: () => void) {
    if (this.cartCreated && this.sessionId && this.cartId) {
      cb();
      return;
    }

    this.http.post<any>(`${this.BASE_URL}/cart/create`, { machineId })
      .subscribe(res => {
        this.sessionId = res.data.sessionId;
        this.cartId = res.data.cartId;
        this.cartCreated = true;

        if (this.isBrowser && this.sessionId) {
          localStorage.setItem('CART_SESSION_ID', this.sessionId);
        }
        cb();
      });
  }

  addToCart(item: SelectedItem, machineId: number) {
    const qty = Number(item.quantity) || 1;

    const existing = this.cartItems.find(x => x.slotId === item.slotId);
    if (existing) existing.quantity += qty;
    else this.cartItems.push({ ...item, quantity: qty });

    this.items$.next([...this.cartItems]);

    this.createCartIfNeeded(machineId, () => {
      this.http.post(`${this.BASE_URL}/cart/items`, {
        sessionId: this.sessionId,
        items: [{ itemId: item.product.productId, quantity: qty }]
      }).subscribe();
    });
  }

  updateQuantity(slotId: string, diff: number) {
    const item = this.cartItems.find(i => i.slotId === slotId);
    if (!item || !this.sessionId) return;

    item.quantity += diff;
    if (item.quantity <= 0) {
      this.cartItems = this.cartItems.filter(i => i.slotId !== slotId);
    }

    this.items$.next([...this.cartItems]);

    this.http.post(`${this.BASE_URL}/cart/items/update`, {
      sessionId: this.sessionId,
      items: [{ itemId: item.product.productId, quantity: diff }]
    }).subscribe();
  }

  removeItem(slotId: string) {
    if (!this.sessionId) return;
    return this.http.delete(
      `${this.BASE_URL}/cart/item/${slotId}`,
      { params: { sessionId: this.sessionId } }
    );
  }

  getCartTotals(cartId: number) {
    return this.http.get<any>(`${this.BASE_URL}/cart/${cartId}/totals`);
  }

  clear() {
    this.cartItems = [];
    this.items$.next([]);
    localStorage.removeItem('CART_SESSION_ID');
    this.sessionId = null;
    this.cartId = null;
    this.cartCreated = false;
  }

  login(payload: { email: string; password: string }) {
    return this.http.post<any>(`${this.BASE_URL}/guest/login`, payload);
  }
}
