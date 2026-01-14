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
]
,
  providers: [VendingDashboardViewModel],
  templateUrl: './vending-dashboard.component.html',
  styleUrls: ['./vending-dashboard.component.scss'],
})
export class VendingDashboardComponent implements OnInit, OnDestroy {

  // ⭐ added (optional mirror of vm.totalAmount)
  totalAmount: number = 0;

  // Sidebar state
  sidebarOpen: boolean = false;

  constructor(
    public vm: VendingDashboardViewModel,
    private router: Router,
    private route: ActivatedRoute,
    private cartService: CartService
  ) {}

  showLoader = false;
  loading = true;

  // USER POPUP
  showUserPopup = true;
  user = { name: '', contact: '' };
  userIdentifier = '';
  isSubmitted = false;

  // OTP POPUP
  showVerifyOtpPopup = false;
  generatedOtp = '';
  enteredOtp = '';

  private cartSub!: Subscription;

  // ⭐⭐⭐ ADDED — USERNAME HANDLING
  userName: string | null = null;

goToCart() {
    this.router.navigate(['/cart']);
  }

  ngOnInit(): void {
    // Get machine ID from route params or use default 1
    this.route.params.subscribe(params => {
      const machineId = params['machineId'] ? +params['machineId'] : 1;
      console.log('🏭 Machine ID:', machineId);
      
      this.vm.load(machineId); // Pass machine ID to load method
    });

    // ⭐⭐⭐ FIXED — Initialize products after API load
    this.vm.products$.subscribe((products: any[]) => {
      if (products && products.length > 0) {
        products.forEach((p: any) => p.quantity = 0);
        this.loading = false;
        console.log('✅ Loading complete, loading=false');
      }
    });

    // ⭐⭐⭐ ADDED — LOAD NAME FROM LOCAL STORAGE
    if (typeof localStorage !== 'undefined') {
      this.userName = localStorage.getItem('username');
    }


    // 🟢 LIVE TOTAL PRICE AUTO UPDATE
    this.cartSub = this.cartService.items$.subscribe((items: any[]) => {
      console.log('Cart items updated:', items);
      
      // Update selectedItems from cart service - properly map to SelectedItem interface
      this.vm.selectedItems = items.map(item => ({
        product: {
          slotId: item.slotId,
          productId: item.productId,
          name: item.name,
          price: item.price,
          stock: item.stock || 0,
          image: item.image,
          color: item.color
        },
        quantity: item.quantity,
        slotId: item.slotId,
        price: item.price,
        name: item.name,
        image: item.image,
        color: item.color
      }));

      // Calculate total from cart items
      this.vm.totalAmount = items.reduce(
        (sum: number, item: any) =>
          sum + Number(item.price) * Number(item.quantity || 0),
        0
      );

      // Update display total
      this.totalAmount = this.vm.totalAmount;
    });
  }

  // New method to load products from API
  loadProductsFromApi(): void {
    console.log('🔄 Starting API load...');
    
    // Get machine ID from route params or use default 1
    this.route.params.subscribe(params => {
      const machineId = params['machineId'] ? +params['machineId'] : 1;
      console.log('🏭 Machine ID:', machineId);
      
      this.vm.load(machineId); // Pass machine ID to load method
      
      // Set loading to false after a short delay to allow vm.products to be populated
      setTimeout(() => {
        if (this.vm.products && this.vm.products.length > 0) {
          this.vm.products.forEach((p: any) => p.quantity = 0);
          this.loading = false;
          console.log('✅ Loading complete, loading=false');
        }
      }, 100);
    });
    
    // Subscribe to service to get real data
    this.vm.products$.subscribe((products: any[]) => {
      console.log('📦 Products received:', products?.length || 0, 'items');
      console.log('📦 vm.products length:', this.vm.products?.length || 0);
      
      if (products && products.length > 0) {
        // Products are already in vm.products, just set loading to false
        this.vm.products.forEach((p: any) => p.quantity = 0);
        this.loading = false;
        console.log('✅ Loading complete, loading=false');
      } else {
        console.log('⚠️ No products received');
      }
    });

    // Fallback timeout in case API takes too long
    setTimeout(() => {
      if (this.loading) {
        console.warn('⏰ API taking too long, using fallback data');
        this.loadFallbackData();
      }
    }, 5000);
  }

  // Fallback method for when API is unavailable
  loadFallbackData(): void {
    const fallbackProducts = [
      { name: 'Energy Drink', price: 45, stock: 12, image: 'assets/redbull.png', color: '#1E40AF' },
      { name: 'Potato Chips', price: 30, stock: 8, image: 'assets/lays.png', color: '#DC2626' },
      { name: 'ChocolateBar', price: 25, stock: 10, image: 'assets/chocolate.png', color: '#7C3AED' },
      { name: 'Soda Can', price: 35, stock: 6, image: 'assets/coke.png', color: '#B91C1C' }
    ];
    
    // Map fallback data to match Product interface and assign to vm.products
    this.vm.products = fallbackProducts.map((item, index) => ({
      slotId: (index + 1).toString(),
      productId: (index + 1).toString(),
      name: item.name,
      price: item.price,
      stock: item.stock,
      image: item.image,
      color: item.color
    }));
    
    this.vm.products.forEach((p: any) => p.quantity = 0);
    this.loading = false;
  }

  updateTotal() {
  this.calculateDashboardTotal();
}

 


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

    this.cartService.addToCart({
  product: {
    slotId: item.slotId,
    productId: item.productId,
    name: item.name,
    price: Number(item.price),
    stock: item.stock,
    image: item.image,
    color: item.color
  },
  quantity: 1,
  slotId: item.slotId,
  price: Number(item.price),
  name: item.name,
  image: item.image,
  color: item.color
}, this.vm.machine?.id ? 1 : 0);


    const selected = this.vm.selectedItems.find(
      (x: any) =>
        x.product.productId === item.productId ||
        x.product.slotId === item.slotId
    );

    if (selected) {
      selected.quantity = item.quantity;
    }
    this.calculateDashboardTotal();
    this.updateTotal();
    // Update cart service with new quantity
    this.updateCartQuantity(item);
  }

  decreaseQty(item: any) {
    if (!item.quantity || item.quantity <= 0) return;

    item.quantity--;
    this.cartService.updateQuantity(item.slotId, -1);

    if (item.quantity < 0) item.quantity = 0;

    const selected = this.vm.selectedItems.find(
      (x: any) =>
        x.product.productId === item.productId ||
        x.product.slotId === item.slotId
    );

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
    this.updateTotal();
    // Update cart service with new quantity
    this.updateCartQuantity(item);
  }

  onQtyInput(item: any) {
    if (!item.quantity || item.quantity < 0) item.quantity = 0;
    if (item.quantity > item.stock) item.quantity = item.stock;

    const selected = this.vm.selectedItems.find(
      (x: any) =>
        x.product.productId === item.productId ||
        x.product.slotId === item.slotId
    );

    if (selected) selected.quantity = Number(item.quantity);

    this.cartService.updateQuantity(item.slotId, Number(item.quantity));
    this.calculateDashboardTotal();
    this.updateTotal();
    // Update cart service with new quantity
    this.updateCartQuantity(item);
  }

  buyNow(item: any) {
    if (!item.quantity || item.quantity === 0) {
      item.quantity = 1;
    }

    const payload: any = {
      slotId: item.slotId,
      productId: item.productId,
      name: item.name,
      price: Number(item.price),
      image: item.image,
      quantity: Number(item.quantity)
    };

    this.cartService.addToCart({
  product: {
    slotId: item.slotId,
    productId: item.productId,
    name: item.name,
    price: Number(item.price),
    stock: item.stock,
    image: item.image,
    color: item.color
  },
  quantity: 1,
  slotId: item.slotId,
  price: Number(item.price),
  name: item.name,
  image: item.image,
  color: item.color
}, this.vm.machine?.id ? 1 : 0);


    this.router.navigate(['/cart']);
  }

  // Sidebar toggle method
  toggleSidebar() {
    this.sidebarOpen = !this.sidebarOpen;
  }

  sendOtp() {
    this.isSubmitted = true;

    if (!this.user.name || !this.userIdentifier) return;

    this.user.contact = this.userIdentifier;

    this.generatedOtp = Math.floor(100000 + Math.random() * 900000).toString();

    this.showUserPopup = false;
    this.showVerifyOtpPopup = true;
  }

  verifyOtp() {
    if (this.enteredOtp === this.generatedOtp) {
      alert('OTP Verified Successfully');

      // ⭐⭐⭐ ADDED — SAVE USER NAME FOR HEADER USE
      if (typeof localStorage !== 'undefined') {
        localStorage.setItem('username', this.user.name);
        this.userName = this.user.name;
      }

      this.showVerifyOtpPopup = false;
      this.router.navigate(['/dashboard']);
    } else {
      alert('Invalid OTP');
    }
  }

  resendOtp() {
    this.generatedOtp = Math.floor(100000 + Math.random() * 900000).toString();
    alert('OTP Resent');
  }

  calculateDashboardTotal() {
    // Calculate total from cart service items instead of local products
    this.totalAmount = this.vm.selectedItems.reduce(
      (sum: number, item: any) =>
        sum + Number(item.price) * Number(item.quantity || 0),
      0
    );
    console.log("TOTAL = ", this.totalAmount);
  }

  // Helper method to sync products with cart
  syncProductsWithCart(cartItems: any[]) {
    cartItems.forEach(cartItem => {
      const product = this.vm.products.find(p => 
        p.productId === cartItem.productId || p.slotId === cartItem.slotId
      );
      if (product) {
        product.quantity = cartItem.quantity;
      }
    });
  }

  // Helper method to update cart service with current quantity
  updateCartQuantity(item: any) {
    if (item.quantity > 0) {
      // Use updateQuantity with difference instead of absolute value
      const cartItem = this.vm.selectedItems.find(s => 
        s.product.slotId === item.slotId || s.slotId === item.slotId
      );
      const currentQty = cartItem ? cartItem.quantity : 0;
      const difference = item.quantity - currentQty;
      if (difference !== 0) {
        this.cartService.updateQuantity(item.slotId, difference);
      }
    } else {
      // Remove from cart if quantity is 0 by updating with negative current quantity
      const cartItem = this.vm.selectedItems.find(s => 
        s.product.slotId === item.slotId || s.slotId === item.slotId
      );
      if (cartItem) {
        this.cartService.updateQuantity(item.slotId, -cartItem.quantity);
      }
    }
  }

  ngOnDestroy(): void {
    if (this.cartSub) this.cartSub.unsubscribe();
  }

  addToCart(item: any) {
    item.quantity = 1;

    const payload: any = {
      slotId: item.slotId,
      productId: item.productId,
      name: item.name,
      price: Number(item.price),
      image: item.image,
      quantity: 1
    };

this.cartService.addToCart({
  product: {
    slotId: item.slotId,
    productId: item.productId,
    name: item.name,
    price: Number(item.price),
    stock: item.stock,
    image: item.image,
    color: item.color
  },
  quantity: 1,
  slotId: item.slotId,
  price: Number(item.price),
  name: item.name,
  image: item.image,
  color: item.color
}, this.vm.machine?.id ? 1 : 0);


    const idx = this.vm.selectedItems.findIndex(
      (s: any) =>
        s.product.productId === item.productId ||
        s.product.slotId === item.slotId
    );

    if (idx >= 0) {
      this.vm.selectedItems[idx].quantity += 1;
    } else {
      this.vm.selectedItems.push({ product: item, quantity: 1 } as any);
    }
    this.calculateDashboardTotal();
    this.updateTotal();
  }

  // TrackBy function for ngFor performance
  trackByProductId(index: number, product: any): string {
    return product.productId;
  }
}
