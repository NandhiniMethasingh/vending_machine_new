import { Component } from '@angular/core';
import { CartService } from '../services/cart.service';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { CommonModule } from '@angular/common';
import { DialogModule } from 'primeng/dialog';
import { Router } from '@angular/router';
import { BehaviorSubject } from 'rxjs';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, FormsModule, ButtonModule, CardModule, DialogModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.scss']
})
export class CartComponent {

  items: any[] = [];

  // totals like Swiggy / Zomato layout
  subTotal = 0;
  gstTotal = 0;
  grandTotal = 0;

  showDetailsDialog = false;
  selectedProduct: any = null;

  // ⭐ Added for checkbox
  createUser: boolean = false;

  constructor(
    public cartService: CartService,
    private router: Router
  ) {
    this.refresh();
  }
  private itemsSubject = new BehaviorSubject<any[]>([]);
items$ = this.itemsSubject.asObservable();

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
  }

  // =========================
  // 🔼 INCREASE QTY
  // =========================
  increase(slotId: string) {
    if (typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, +1);
    }
    this.refresh();
  }

  // =========================
  // 🔽 DECREASE QTY
  // =========================
  decrease(slotId: string) {
    if (typeof this.cartService.updateQuantity === 'function') {
      this.cartService.updateQuantity(slotId, -1);
    }
    this.refresh();
  }

  // =========================
  // ✍ DIRECT QUANTITY INPUT
  // =========================
  setQuantity(slotId: string, value: number) {
    const qty = Math.max(1, Number(value) || 1);

    const item = this.items.find(i => i.slotId === slotId);
    if (!item) return;

    const diff = qty - item.quantity;

    if (diff !== 0 && typeof this.cartService.updateQuantity === 'function') {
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

  // =========================
  // 🔍 PRODUCT DETAILS POPUP
  // =========================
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
