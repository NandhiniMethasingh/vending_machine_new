import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { AvatarModule } from 'primeng/avatar';
import { DividerModule } from 'primeng/divider';
import { BadgeModule } from 'primeng/badge';
import { Router } from '@angular/router';
import { VendingDashboardViewModel } from '../../viewmodels/vending-dashboard.viewmodel';
import { CartService } from '../../services/cart.service';
import { SkeletonModule } from 'primeng/skeleton';

@Component({
  selector: 'app-vending-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    CardModule,
    ButtonModule,
    AvatarModule,
    DividerModule,
    BadgeModule,
    SkeletonModule
  ],
  providers: [VendingDashboardViewModel],
  templateUrl: './vending-dashboard.component.html',
  styleUrls: ['./vending-dashboard.component.scss'],
})
export class VendingDashboardComponent implements OnInit {

  constructor(
    public vm: VendingDashboardViewModel,
    private router: Router,
    private cartService: CartService
  ) {}
 
  loading = true; // 🔥 IMPORTANT
  products: any[] = [];

  
  ngOnInit(): void {
    this.vm.load();
        
    setTimeout(() => {
      this.products = [
        { name: 'Energy Drink', price: 45, stock: 12, image: 'assets/redbull.png' },
        { name: 'Potato Chips', price: 30, stock: 8, image: 'assets/lays.png' },
        { name: 'Chocolate Bar', price: 25, stock: 10, image: 'assets/chocolate.png' },
        { name: 'Soda Can', price: 35, stock: 6, image: 'assets/coke.png' }
      ];
      this.loading = false;
    }, 2000); // mimic backend
  }

  // when user taps "Add to cart" — set qty in UI and sync to CartService
  addToCart(item: any) {
    // ensure quantity shown on dashboard
    item.quantity = 1;

    // build payload with quantity included
    const payload: any = {
      slotId: item.slotId,
      productId: item.productId,
      name: item.name,
      price: Number(item.price),
      image: item.image,
      quantity: 1
    };

    // call service (service will merge/increment if item exists)
    this.cartService.addToCart(payload as any);
     // ===== keep vm.selectedItems in sync (so footer shows the item) =====
  const idx = this.vm.selectedItems.findIndex((s: any) => s.product.productId === item.productId || s.product.slotId === item.slotId);
  if (idx >= 0) {
    // increase quantity in vm.selectedItems
    this.vm.selectedItems[idx].quantity += 1;
  } else {
    // add new selected item (vm expects product wrapper)
    this.vm.selectedItems.push({ product: item, quantity: 1 } as any);

  }

  // recalc total on vm (so footer displays correct amount)
  this.vm.totalAmount = this.vm.selectedItems.reduce((sum: number, s: any) => sum + (Number(s.product.price) || 0) * (s.quantity || 0), 0);
}

  // increase from pill (+)
  increaseQty(item: any) {
    if (!item.quantity) {
      item.quantity = 0;
    }
    item.quantity++;

    const payload: any = {
      slotId: item.slotId,
      productId: item.productId,
      name: item.name,
      price: Number(item.price),
      image: item.image,
      quantity: 1
    };

    this.cartService.addToCart(payload as any);
  }

  // decrease from pill (-)
  decreaseQty(item: any) {
    if (!item.quantity) {
      return;
    }

    item.quantity--;

    // update cart service by -1
    this.cartService.updateQuantity(item.slotId, -1);

    if (item.quantity < 0) {
      item.quantity = 0;
    }
  }

  // navigation method for the "Go to Cart" button
  goToCart() {
    this.router.navigate(['/cart']);
  }
}
