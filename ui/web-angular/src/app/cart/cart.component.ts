import { Component, OnInit } from '@angular/core';
import { CartService } from '../services/cart.service';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { CommonModule } from '@angular/common';
import { DialogModule } from 'primeng/dialog';
<<<<<<< HEAD
import { Router } from '@angular/router';
import { BehaviorSubject } from 'rxjs';
import { FormsModule } from '@angular/forms';
=======
import { MessageService } from 'primeng/api';
import { ToastModule } from 'primeng/toast';
import { ProgressSpinnerModule } from 'primeng/progressspinner';
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2

@Component({
  selector: 'app-cart',
  standalone: true,
<<<<<<< HEAD
  imports: [CommonModule, FormsModule, ButtonModule, CardModule, DialogModule],
=======
  imports: [CommonModule, ButtonModule, CardModule, DialogModule, ToastModule, ProgressSpinnerModule],
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.scss']
})
export class CartComponent implements OnInit {

  items: any[] = [];
<<<<<<< HEAD

  // totals like Swiggy / Zomato layout
  subTotal = 0;
  gstTotal = 0;
  grandTotal = 0;
=======
  total = 0;
  loading = false;
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2

  showDetailsDialog = false;
  selectedProduct: any = null;

<<<<<<< HEAD
  // ⭐ Added for checkbox
  createUser: boolean = false;

  constructor(
    public cartService: CartService,
    private router: Router
  ) {
=======
  constructor(
    public cartService: CartService,
    private messageService: MessageService
  ) {}

  ngOnInit() {
    this.initializeFromSessionStorage();
    this.subscribeToCartUpdates();
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
    this.refresh();
  }
  private itemsSubject = new BehaviorSubject<any[]>([]);
items$ = this.itemsSubject.asObservable();

<<<<<<< HEAD
updateItems(items: any[]) {
  this.itemsSubject.next([...items]);
}

  // =========================
  // 🔁 REFRESH CART + TOTALS
  // =========================
  refresh() {
    // load cart items
    if (typeof this.cartService.getCartItems === 'function') {
      this.items = this.cartService.getCartItems() || [];
    } else {
      // fallback
      // @ts-ignore
      this.items = this.cartService.items || [];
    }

    // ---------- SUB TOTAL ----------
    this.subTotal = this.items.reduce(
      (sum, it) => sum + (Number(it.price) || 0) * (it.quantity || 0),
      0
    );

    // ---------- GST 5% ----------
    this.gstTotal = Number((this.subTotal * 0.05).toFixed(2));

    // ---------- GRAND TOTAL ----------
    this.grandTotal = Number((this.subTotal + this.gstTotal).toFixed(2));
=======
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
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
  }

  // =========================
  // 🔼 INCREASE QTY
  // =========================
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

  // =========================
  // 🔽 DECREASE QTY
  // =========================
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

  // =========================
  // ✍ DIRECT QUANTITY INPUT
  // =========================
  setQuantity(slotId: string, value: number) {
    const qty = Math.max(1, Number(value) || 1);
    const item = this.items.find(i => i.slotId === slotId);
    if (!item) return;

    const diff = qty - item.quantity;
<<<<<<< HEAD

    if (diff !== 0 && typeof this.cartService.updateQuantity === 'function') {
=======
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
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
      this.cartService.updateQuantity(slotId, diff);
    }

    this.refresh();
  }

  onQuantityInput(slotId: string, event: any) {
    const value = event.target.value;
    if (value === '' || value === null) return;
    this.setQuantity(slotId, Number(value));
  }

  onQuantityBlur(slotId: string, event: any) {
    const value = Number(event.target.value);
    if (!value || value < 1) {
      this.setQuantity(slotId, 1);
    }
  }

<<<<<<< HEAD
  // =========================
  // 🔍 PRODUCT DETAILS POPUP
  // =========================
=======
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

>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
  openDetails(item: any) {
    this.selectedProduct = item;
    this.showDetailsDialog = true;
  }

  closeDetails() {
    this.selectedProduct = null;
    this.showDetailsDialog = false;
  }

  // ⭐⭐⭐ ADDED – VIEW MENU HANDLER
  viewMenu(item: any) {
    this.openDetails(item);
  }
  // ⭐⭐⭐ END ADDED

  // =========================
  // ✔ PROCEED TO CHECKOUT
  // =========================
  goToCheckout() {
    this.router.navigate(['/checkout']);
  }
  goToSignin() {
  this.router.navigate(['/signin']);
}

  goToCreate() {
  this.router.navigate(['/create-account']);
}
skip() {
  this.createUser = false;
}

createAccount() {
  console.log("Account create clicked");
}

proceedToPay() {
  this.router.navigate(['/loading']);
     setTimeout(() => {
      this.router.navigate(['/payment-success']);
   }, 2000);
}



  // =========================
  // 🔙 CONTINUE SHOPPING / DASHBOARD
  // =========================
  goToDashboard() {
    this.router.navigate(['/dashboard']);
  }
  

}
