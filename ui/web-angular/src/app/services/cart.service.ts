import { Injectable } from '@angular/core';
import { SelectedItem } from '../models/product.model';

@Injectable({
  providedIn: 'root'
})
export class CartService {

  cartItems: SelectedItem[] = [];

  /**
   * Add to cart.
   * Accepts a SelectedItem-like object. If an item with the same slotId exists,
   * we increase its quantity by the incoming item's quantity (or by 1 if not provided).
   */
  addToCart(item: SelectedItem) {
    const existing = this.cartItems.find(x => x.slotId === item.slotId);

    const incomingQty = (item.quantity && Number(item.quantity)) ? Number(item.quantity) : 1;

    if (existing) {
      existing.quantity += incomingQty;
    } else {
      // ensure quantity is set when pushing
      this.cartItems.push({
        ...item,
        quantity: incomingQty
      });
    }
  }

  getCartItems() {
    return this.cartItems;
  }

  updateQuantity(slotId: string, change: number) {
    const item = this.cartItems.find(x => x.slotId === slotId);
    if (!item) return;

    item.quantity += change;
    if (item.quantity <= 0) {
      this.cartItems = this.cartItems.filter(x => x.slotId !== slotId);
    }
  }

  getTotal() {
    return this.cartItems.reduce((sum, i) => sum + (Number(i.price) || 0) * (i.quantity || 0), 0);
  }

  // optional helper
  clear() {
    this.cartItems = [];
  }
}
