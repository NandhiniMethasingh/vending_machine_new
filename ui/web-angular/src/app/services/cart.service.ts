import { Injectable } from '@angular/core';
import { SelectedItem } from '../models/product.model';
<<<<<<< HEAD
import { BehaviorSubject } from 'rxjs';
import { map } from 'rxjs/operators';
=======
import { CartApiService, CartInitResponse, CartAddResponse, CartGetResponse } from './cart-api.service';
import { Observable, BehaviorSubject } from 'rxjs';

export interface CartItem {
  itemId: number;
  itemName: string;
  quantity: number;
  unitPrice: number;
  totalAmount: number;
}

export interface Cart {
  cartId: number;
  sessionId: string;
  machineId: number;
  status: string;
  totalPieces?: number;
  totalAmount?: number;
  items?: CartItem[];
}
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2

@Injectable({
  providedIn: 'root'
})
export class CartService {
  private cart: Cart | null = null;
  private cartItemsSubject = new BehaviorSubject<SelectedItem[]>([]);
  private cartTotalSubject = new BehaviorSubject<number>(0);
  private loadingSubject = new BehaviorSubject<boolean>(false);
  private sessionId: string | null = null;
  private cartId: number | null = null;

  cartItems$ = this.cartItemsSubject.asObservable();
  cartTotal$ = this.cartTotalSubject.asObservable();
  loading$ = this.loadingSubject.asObservable();

<<<<<<< HEAD
  // 🟢 observable stream for dashboard total auto-update
  items$ = new BehaviorSubject<SelectedItem[]>([]);

  // ⭐ NEW — live total observable (optional but useful)
  total$ = this.items$.pipe(
    map(items =>
      items.reduce(
        (sum, i) => sum + (Number(i.price) || 0) * (i.quantity || 0),
        0
      )
    )
  );

  addToCart(item: SelectedItem) {
    const existing = this.cartItems.find(x => x.slotId === item.slotId);
=======
  constructor(
    private cartApiService: CartApiService
  ) {
  }

  setSessionData(sessionId: string, cartId: number) {
    this.sessionId = sessionId;
    this.cartId = cartId;
    this.refreshCart();
  }

  initializeCart(sessionId: string, machineId: number): Observable<Cart> {
    this.loadingSubject.next(true);
    return new Observable(observer => {
      this.cartApiService.initializeCart(sessionId, machineId).subscribe({
        next: (response: CartInitResponse) => {
          this.cart = {
            cartId: response.cartId,
            sessionId: response.sessionId,
            machineId: response.machineId,
            status: response.status,
            totalPieces: response.totalPieces || 0,
            totalAmount: response.totalAmount || 0,
            items: response.items || []
          };
          this.updateLocalCart();
          observer.next(this.cart);
          observer.complete();
          this.loadingSubject.next(false);
        },
        error: (error) => {
          observer.error(error);
          this.loadingSubject.next(false);
        }
      });
    });
  }

  // Add items to cart using backend API
  addToCart(itemId: number, quantity: number = 1): Observable<Cart> {
    if (!this.cart) {
      throw new Error('Cart not initialized. Call initializeCart first.');
    }

    this.loadingSubject.next(true);
    return new Observable(observer => {
      this.cartApiService.addToCart(this.cart!.cartId, itemId, quantity).subscribe({
        next: (response: CartAddResponse) => {
          this.cart = {
            cartId: response.cartId,
            sessionId: response.sessionId,
            machineId: response.machineId,
            status: response.status,
            totalPieces: response.totalPieces,
            totalAmount: response.totalAmount,
            items: response.items
          };
          this.updateLocalCart();
          observer.next(this.cart);
          observer.complete();
          this.loadingSubject.next(false);
        },
        error: (error) => {
          observer.error(error);
          this.loadingSubject.next(false);
        }
      });
    });
  }

  // Legacy method for backward compatibility
  addToCartLegacy(item: SelectedItem) {
    if (!this.cart) {
      console.warn('Cart not initialized. Using local fallback.');
      this.addToCartLocal(item);
      return;
    }

    const itemId = parseInt(item.slotId);
    this.addToCart(itemId, item.quantity || 1).subscribe({
      error: (error) => {
        console.error('Failed to add item to cart:', error);
        this.addToCartLocal(item);
      }
    });
  }

  // Local fallback method
  private addToCartLocal(item: SelectedItem) {
    const currentItems = this.cartItemsSubject.value;
    const existing = currentItems.find(x => x.slotId === item.slotId);
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2

    const incomingQty =
      (item.quantity && Number(item.quantity))
        ? Number(item.quantity)
        : 1;

    if (existing) {
      existing.quantity += incomingQty;
    } else {
<<<<<<< HEAD
      this.cartItems.push({
=======
      currentItems.push({
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
        ...item,
        quantity: incomingQty
      });
    }

<<<<<<< HEAD
    // 🟢 notify subscribers
    this.items$.next(this.cartItems);
=======
    this.cartItemsSubject.next(currentItems);
    this.updateTotal();
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
  }

  // Update quantity of existing item
  updateQuantity(slotId: string, change: number) {
<<<<<<< HEAD
    const item = this.cartItems.find(x => x.slotId === slotId);

    if (!item) return;

    item.quantity += change;

    if (item.quantity <= 0) {
      this.cartItems = this.cartItems.filter(x => x.slotId !== slotId);
    }

    // ⭐⭐ NEW — emit AFTER mutation
    this.items$.next(this.cartItems);
  }

  getTotal() {
    return this.cartItems.reduce(
      (sum, i) => sum + (Number(i.price) || 0) * (i.quantity || 0),
      0
    );
  }

  clear() {
    this.cartItems = [];

    // 🟢 notify subscribers
    this.items$.next(this.cartItems);
=======
    const currentItems = this.cartItemsSubject.value;
    const item = currentItems.find(x => x.slotId === slotId);
    
    if (!item) return;

    const newQuantity = item.quantity + change;
    
    if (newQuantity <= 0) {
      // Remove item
      const updatedItems = currentItems.filter(x => x.slotId !== slotId);
      this.cartItemsSubject.next(updatedItems);
    } else {
      // Update quantity
      item.quantity = newQuantity;
      this.cartItemsSubject.next([...currentItems]);
    }
    
    this.updateTotal();
  }

  // Get current cart items
  getCartItems(): SelectedItem[] {
    return this.cartItemsSubject.value;
  }

  // Get current cart total
  getTotal(): number {
    return this.cartTotalSubject.value;
  }

  // Get current cart
  getCurrentCart(): Cart | null {
    return this.cart;
  }

  // Refresh cart from backend
  refreshCart(): Observable<Cart> {
    if (!this.cart) {
      throw new Error('Cart not initialized');
    }

    this.loadingSubject.next(true);
    return new Observable(observer => {
      this.cartApiService.getCart(this.cart!.cartId).subscribe({
        next: (response: CartGetResponse) => {
          this.cart = {
            cartId: response.cartId,
            sessionId: response.sessionId,
            machineId: response.machineId,
            status: response.status,
            totalPieces: response.totalPieces,
            totalAmount: response.totalAmount,
            items: response.items
          };
          this.updateLocalCart();
          observer.next(this.cart);
          observer.complete();
          this.loadingSubject.next(false);
        },
        error: (error) => {
          observer.error(error);
          this.loadingSubject.next(false);
        }
      });
    });
  }

  // Clear cart
  clear() {
    this.cart = null;
    this.cartItemsSubject.next([]);
    this.cartTotalSubject.next(0);
    this.sessionId = null;
    this.cartId = null;
  }

  // Clear session storage and cart
  clearSession() {
    if (typeof window !== 'undefined' && typeof localStorage !== 'undefined') {
      localStorage.removeItem('sessionId');
      localStorage.removeItem('cartId');
      localStorage.removeItem('machineId');
      localStorage.removeItem('user');
    }
    this.clear();
  }

  // Update local cart from backend cart
  private updateLocalCart() {
    if (!this.cart) return;

    const selectedItems: SelectedItem[] = (this.cart.items || []).map(item => ({
      slotId: item.itemId.toString(),
      product: {
        slotId: item.itemId.toString(),
        productId: item.itemId.toString(),
        name: item.itemName,
        price: item.unitPrice,
        stock: 0,
        image: 'assets/default-product.png'
      },
      quantity: item.quantity,
      price: item.unitPrice,
      name: item.itemName,
      image: 'assets/default-product.png'
    }));

    this.cartItemsSubject.next(selectedItems);
    this.cartTotalSubject.next(this.cart.totalAmount || 0);
  }

  // Update total from local items
  private updateTotal() {
    const items = this.cartItemsSubject.value;
    const total = items.reduce((sum, item) => sum + (Number(item.price) || 0) * (item.quantity || 0), 0);
    this.cartTotalSubject.next(total);
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
  }
}
