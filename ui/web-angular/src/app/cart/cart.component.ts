import { Component, OnInit } from '@angular/core';
import { CartService } from '../services/cart.service';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { CommonModule } from '@angular/common';
import { DialogModule } from 'primeng/dialog';
import { MessageService } from 'primeng/api';
import { ToastModule } from 'primeng/toast';
import { ProgressSpinnerModule } from 'primeng/progressspinner';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, ButtonModule, CardModule, DialogModule, ToastModule, ProgressSpinnerModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.scss']
})
export class CartComponent implements OnInit {

  items: any[] = [];
  total = 0;
  loading = false;

  showDetailsDialog = false;
  selectedProduct: any = null;

  constructor(
    public cartService: CartService,
    private messageService: MessageService
  ) {}

  ngOnInit() {
    this.initializeFromSessionStorage();
    this.subscribeToCartUpdates();
    this.refresh();
  }

  private initializeFromSessionStorage() {
    // Check if we're in browser environment
    if (typeof window === 'undefined' || typeof localStorage === 'undefined') {
      return;
    }

    const sessionId = localStorage.getItem('sessionId');
    const cartId = localStorage.getItem('cartId');
    
    if (sessionId && cartId) {
      this.cartService.setSessionData(sessionId, parseInt(cartId));
    }
  }

  private subscribeToCartUpdates() {
    this.cartService.cartItems$.subscribe(items => {
      this.items = items;
    });

    this.cartService.cartTotal$.subscribe(total => {
      this.total = total;
    });

    this.cartService.loading$.subscribe(loading => {
      this.loading = loading;
    });
  }

  refresh() {
    const currentCart = this.cartService.getCurrentCart();
    if (currentCart) {
      this.cartService.refreshCart().subscribe({
        next: (cart) => {
          console.log('Cart refreshed successfully');
        },
        error: (error) => {
          console.error('Failed to refresh cart:', error);
          this.messageService.add({
            severity: 'error',
            summary: 'Error',
            detail: 'Failed to refresh cart'
          });
        }
      });
    }
  }

  increase(slotId: string) {
    const item = this.items.find(i => i.slotId === slotId);
    if (!item) return;

    const itemId = parseInt(item.productId);
    this.cartService.addToCart(itemId, 1).subscribe({
      next: (cart) => {
        this.messageService.add({
          severity: 'success',
          summary: 'Updated',
          detail: 'Cart updated successfully'
        });
      },
      error: (error) => {
        console.error('Failed to update cart:', error);
        this.messageService.add({
          severity: 'error',
          summary: 'Error',
          detail: 'Failed to update cart'
        });
      }
    });
  }

  decrease(slotId: string) {
    const item = this.items.find(i => i.slotId === slotId);
    if (!item || item.quantity <= 1) {
      // Remove item if quantity would be 0 or less
      this.removeItem(slotId);
      return;
    }

    // Note: Backend doesn't have a decrease endpoint, so we would need to implement
    // either a remove and re-add, or a dedicated update endpoint
    this.cartService.updateQuantity(slotId, -1);
  }

  removeItem(slotId: string) {
    const item = this.items.find(i => i.slotId === slotId);
    if (!item) return;

    // Note: Backend doesn't have a remove endpoint, this would need to be implemented
    this.cartService.updateQuantity(slotId, -item.quantity);
  }

  // ✅ handle direct typing like 1 → 20
  setQuantity(slotId: string, value: number) {
    const qty = Math.max(1, Number(value) || 1);
    const item = this.items.find(i => i.slotId === slotId);
    if (!item) return;

    const diff = qty - item.quantity;
    if (diff > 0) {
      // Add more items
      const itemId = parseInt(item.productId);
      this.cartService.addToCart(itemId, diff).subscribe({
        next: (cart) => {
          this.messageService.add({
            severity: 'success',
            summary: 'Updated',
            detail: 'Cart updated successfully'
          });
        },
        error: (error) => {
          console.error('Failed to update cart:', error);
          this.messageService.add({
            severity: 'error',
            summary: 'Error',
            detail: 'Failed to update cart'
          });
        }
      });
    } else if (diff < 0) {
      // Decrease items (local fallback for now)
      this.cartService.updateQuantity(slotId, diff);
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

  checkout() {
    const currentCart = this.cartService.getCurrentCart();
    if (!currentCart || !currentCart.items || currentCart.items.length === 0) {
      this.messageService.add({
        severity: 'warn',
        summary: 'Cart Empty',
        detail: 'Your cart is empty. Add items to checkout.'
      });
      return;
    }

    this.messageService.add({
      severity: 'info',
      summary: 'Checkout',
      detail: 'Checkout functionality would be implemented here'
    });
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
