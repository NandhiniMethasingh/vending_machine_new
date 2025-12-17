import { Component } from '@angular/core';
import { CartService } from '../services/cart.service';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, ButtonModule, CardModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css']
})
export class CartComponent {

  // ADDED: properties to bind in the template
  items: any[] = [];
  total = 0;

  constructor(public cartService: CartService) {
    // load items on construction (or you can use ngOnInit if preferred)
    this.refresh();
  }

  // ADDED: refresh view from service
  refresh() {
    // Defensive: ensure methods exist on cartService
    if (!this.cartService) {
      this.items = [];
      this.total = 0;
      return;
    }

    // These methods must exist on your CartService (see note below)
    if (typeof this.cartService.getCartItems === 'function') {
      this.items = this.cartService.getCartItems();
    } else {
      // fallback if method name is different — try reading a property
      // (you should change this to match your service)
      // @ts-ignore
      this.items = this.cartService.items || [];
    }

    if (typeof this.cartService.getTotal === 'function') {
      this.total = this.cartService.getTotal();
    } else {
      // compute total locally as fallback
      this.total = this.items.reduce((s, it) => s + (Number(it.price) || 0) * (it.quantity || 0), 0);
    }
  }

  increase(slotId: string) {
    // Ensure service method exists
    if (typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, +1);
    } else if (typeof (this.cartService as any).addToCart === 'function') {
      // fallback: attempt to find item and call addToCart
      const it = this.items.find(i => i.slotId === slotId || (i.product && i.product.slotId === slotId));
      if (it) {
        (this.cartService as any).addToCart({
          slotId: it.slotId || it.product?.slotId,
          name: it.name || it.product?.name,
          price: Number(it.price ?? it.product?.price) || 0,
          image: it.image || it.product?.image
        }, 1);
      }
    }
    this.refresh();
  }

  decrease(slotId: string) {
    if (typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, -1);
    } else if (typeof (this.cartService as any).removeFromCart === 'function') {
      (this.cartService as any).removeFromCart(slotId);
    } else {
      // try manual adjust fallback
      const it = this.items.find(i => i.slotId === slotId || (i.product && i.product.slotId === slotId));
      if (it) {
        it.quantity = Math.max(0, (it.quantity || 0) - 1);
      }
    }
    this.refresh();
  }
}

