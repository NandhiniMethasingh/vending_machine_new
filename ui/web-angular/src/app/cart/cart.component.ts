import { Component } from '@angular/core';
import { CartService } from '../services/cart.service';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { CommonModule } from '@angular/common';
import { DialogModule } from 'primeng/dialog';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, ButtonModule, CardModule, DialogModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.scss']
})
export class CartComponent {

  items: any[] = [];
  total = 0;

  showDetailsDialog = false;
  selectedProduct: any = null;

  constructor(public cartService: CartService) {
    this.refresh();
  }

  refresh() {
    if (typeof this.cartService.getCartItems === 'function') {
      this.items = this.cartService.getCartItems();
    } else {
      // @ts-ignore
      this.items = this.cartService.items || [];
    }

    if (typeof this.cartService.getTotal === 'function') {
      this.total = this.cartService.getTotal();
    } else {
      this.total = this.items.reduce(
        (s, it) => s + (Number(it.price) || 0) * (it.quantity || 0),
        0
      );
    }
  }

  increase(slotId: string) {
    if (typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, +1);
    }
    this.refresh();
  }

  decrease(slotId: string) {
    if (typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, -1);
    }
    this.refresh();
  }

  // ✅ handle direct typing like 1 → 20
  setQuantity(slotId: string, value: number) {
    const qty = Math.max(1, Number(value) || 1);

    const item = this.items.find(i => i.slotId === slotId);
    if (!item) return;

    const diff = qty - item.quantity;
    if (diff !== 0) {
      this.cartService.updateQuantity(slotId, diff);
      this.refresh();
    }
  }

  // ✅ NEW — triggers while typing
  onQuantityInput(slotId: string, event: any) {
    const value = event.target.value;
    if (value === '' || value === null) return; // allow typing
    this.setQuantity(slotId, Number(value));
  }

  // ✅ NEW — fixes empty / 0 / invalid on blur
  onQuantityBlur(slotId: string, event: any) {
    const value = Number(event.target.value);
    if (!value || value < 1) {
      this.setQuantity(slotId, 1);
    }
  }

  openDetails(item: any) {
    this.selectedProduct = item;
    this.showDetailsDialog = true;
  }

  closeDetails() {
    this.showDetailsDialog = false;
    this.selectedProduct = null;
  }
}
