import { Injectable } from '@angular/core';
import { Machine } from '../models/machine.model';
import { Product, SelectedItem, VendingDashboardDto  } from '../models/product.model';
import { VendingService } from '../services/vending.service';
import { Observable, BehaviorSubject } from 'rxjs';

@Injectable()
export class VendingDashboardViewModel {
  machine: Machine | null = null;
  products: Product[] = [];
  selectedItems: SelectedItem[] = [];
  totalAmount = 0;
  
  // Add observable for products
  private productsSubject = new BehaviorSubject<Product[]>([]);
  products$ = this.productsSubject.asObservable();

  constructor(private vendingService: VendingService) {
    this.machine = {
      id: 'MACHINE-001',
      location: 'Mall Entrance',
      status: 'ACTIVE',
    };
  }

  load(machineId: number = 1): void {
    // Load real data from API
    this.vendingService.getDashboard(machineId).subscribe({
      next: (data: VendingDashboardDto) => {
        this.machine = data.machine;
        this.products = data.products;
        this.productsSubject.next(data.products);
        console.log('Products loaded from API:', data.products);
      },
      error: (error) => {
        console.error('Failed to load products from API:', error);
        // Keep existing products as fallback
      }
    });
  }

  /** how many of this product is in cart */
  getQuantity(product: Product): number {
    const entry = this.selectedItems.find(
      (i) => i.product.productId === product.productId
    );
    return entry ? entry.quantity : 0;
  }

  // 🔼 ADD / "Add to cart" / "+"
  add(p: Product) {
    // no stock left → do nothing
    if (p.stock <= 0) {
      return;
    }

    // decrease stock in machine
    p.stock = p.stock - 1;

    p.quantity = (p.quantity || 0) + 1;

    // update selectedItems and total...
    this.updateSelectedItemFromProduct(p);
    this.recalculateTotal();
  }

  // 🔽 "-" 
  remove(p: Product) {
    const currentQty = p.quantity || 0;

    // nothing in cart → do nothing
    if (currentQty <= 0) {
      return;
    }

    // decrease quantity in cart
    p.quantity = currentQty - 1;

    // increase stock back in machine
    p.stock = p.stock + 1;

    this.updateSelectedItemFromProduct(p);
    this.recalculateTotal();
  }

  private recalculateTotal(): void {
    this.totalAmount = this.selectedItems.reduce(
      (sum, i) => sum + i.product.price * i.quantity,
      0
    );
  }

  // ✅ NEW: keep selectedItems in sync with product.quantity
  private updateSelectedItemFromProduct(p: Product): void {
    const idx = this.selectedItems.findIndex(
      (i) => i.product.productId === p.productId
    );
    const qty = p.quantity || 0;

    if (qty > 0) {
      if (idx >= 0) {
        // update existing line
        this.selectedItems[idx].quantity = qty;
      } else {
        // add new item properly mapped
        this.selectedItems.push({
          product: p,
          slotId: p.slotId,
          name: p.name,
          price: p.price,
          image: p.image,
          quantity: qty
        });
      }
    } else {
      // qty == 0 → remove from selected items
      if (idx >= 0) {
        this.selectedItems.splice(idx, 1);
      }
    }
  }
}
