import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, ActivatedRoute } from '@angular/router';
import { VendingDashboardViewModel } from '../../viewmodels/vending-dashboard.viewmodel';
import { CartService } from '../../services/cart.service';
import { FormsModule } from '@angular/forms';
import { Subscription } from 'rxjs';
import { Button } from 'primeng/button';
import { Card } from 'primeng/card';
import { Dialog } from 'primeng/dialog';
import { Avatar } from 'primeng/avatar';
import { Divider } from 'primeng/divider';
import { Badge } from 'primeng/badge';
import { Skeleton } from 'primeng/skeleton';
import { InputText } from 'primeng/inputtext';

@Component({
  selector: 'app-vending-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    Button,
    Card,
    Dialog,
    Avatar,
    Divider,
    Badge,
    Skeleton,
    InputText,
    FormsModule
  ],
  providers: [VendingDashboardViewModel],
  templateUrl: './vending-dashboard.component.html',
  styleUrls: ['./vending-dashboard.component.scss'],
})
export class VendingDashboardComponent implements OnInit, OnDestroy {

  /* ===============================
     REQUIRED BY TEMPLATE
     =============================== */
  sidebarOpen = false;
  userName: string | null = null;
  totalAmount = 0;
  loading = true;

  private cartSub!: Subscription;

  constructor(
    public vm: VendingDashboardViewModel,
    private router: Router,
    private route: ActivatedRoute,
    private cartService: CartService
  ) {}

  ngOnInit(): void {

    this.route.params.subscribe(params => {
      const machineId = params['machineId'] ? +params['machineId'] : 1;
      this.vm.load(machineId);
    });

    // Load username (used in HTML)
    if (typeof localStorage !== 'undefined') {
      this.userName = localStorage.getItem('username');
    }

    // Initialize UI-only quantity
    this.vm.products$.subscribe((products: any[]) => {
      if (products?.length) {
        products.forEach(p => {
          p.uiQuantity = 0; // ⭐ UI ONLY
        });
        this.loading = false;
      }
    });

    // Cart subscription (read-only sync)
    this.cartSub = this.cartService.items$.subscribe(items => {

this.vm.selectedItems = items.map(item => ({
  product: {
    slotId: item.product.slotId,
    productId: item.product.productId,
    name: item.product.name,
    price: item.product.price,
    stock: item.product.stock,
    image: item.product.image,
    color: item.product.color
  },
  quantity: item.quantity,
  slotId: item.slotId,
  price: item.price,
  name: item.name,
  image: item.image,
  color: item.color
}));


      this.calculateDashboardTotal();
    });
  }

  /* ===============================
     UI ONLY QUANTITY
     =============================== */

  increaseQty(item: any) {
    if (!item.quantity) { item.quantity = 0; } 
    item.quantity++; 
    const payload: any = { 
      slotId: item.slotId, 
      productId: item.productId, 
      name: item.name, 
      price: Number(item.price), 
      image: item.image, 
      quantity: 1 };
  }

  decreaseQty(item: any) {
    if (!item.quantity || item.quantity <= 0) 
      return; item.quantity--; 
    this.cartService.updateQuantity(item.slotId, -1); 
    if (item.quantity < 0) item.quantity = 0; 
    const selected = this.vm.selectedItems.find( 
      (x: any) => 
        x.product.productId === item.productId || 
        x.product.slotId === item.slotId ); 
    if (selected) { 
      selected.quantity = item.quantity; 
      if (item.quantity === 0) { 
        this.vm.selectedItems = this.vm.selectedItems.filter( 
          (x: any) => 
            x.product.productId !== item.productId && 
            x.product.slotId !== item.slotId 
      );
    } 
    } 
      this.calculateDashboardTotal(); 
    }
  

  onQtyInput(item: any) {
    if (!item.uiQuantity || item.uiQuantity < 0) item.uiQuantity = 0;
    if (item.uiQuantity > item.stock) item.uiQuantity = item.stock;
  }

  /* ===============================
     CART UPDATE — ONLY ON ADD
     =============================== */

addToCart(item: any) {

  const qty = item.uiQuantity && item.uiQuantity > 0 ? item.uiQuantity : 1;

  // Ensure item exists in cart (adds 1)
  this.cartService.addToCart(
    {
      product: {
        slotId: item.slotId,
        productId: item.productId,
        name: item.name,
        price: Number(item.price),
        stock: item.stock,
        image: item.image,
        color: item.color
      },
      quantity: qty,
      slotId: item.slotId,
      price: Number(item.price),
      name: item.name,
      image: item.image,
      color: item.color
    },
    this.vm.machine?.id ? 1 : 0
  );


  // Reset UI quantity
  item.uiQuantity = 1;
}
  /* ===============================
     METHODS REQUIRED BY TEMPLATE
     =============================== */

  toggleSidebar() {
    this.sidebarOpen = !this.sidebarOpen;
  }

  goToCart() {
    this.router.navigate(['/cart']);
  }

  buyNow(item: any) {
    // kept ONLY to satisfy template
    this.addToCart(item);
    this.router.navigate(['/cart']);
  }

  calculateDashboardTotal() {
    this.totalAmount = this.vm.selectedItems.reduce(
      (sum: number, item: any) =>
        sum + Number(item.price) * Number(item.quantity || 0),
      0
    );
  }

  ngOnDestroy(): void {
    if (this.cartSub) {
      this.cartSub.unsubscribe();
    }
  }

  trackByProductId(index: number, product: any): string {
    return product.productId;
  }
}
