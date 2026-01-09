import { Injectable } from '@angular/core';
import { SelectedItem } from '../models/product.model';
import { BehaviorSubject } from 'rxjs';
import { map } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class CartService {

  cartItems: SelectedItem[] = [];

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

    const incomingQty =
      (item.quantity && Number(item.quantity))
        ? Number(item.quantity)
        : 1;

    if (existing) {
      existing.quantity += incomingQty;
    } else {
      this.cartItems.push({
        ...item,
        quantity: incomingQty
      });
    }

    // 🟢 notify subscribers
    this.items$.next(this.cartItems);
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
  }
}
