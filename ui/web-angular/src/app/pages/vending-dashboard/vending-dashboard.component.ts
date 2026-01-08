import { Component, OnInit, OnDestroy } from '@angular/core';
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
import { DialogModule } from 'primeng/dialog';
import { InputTextModule } from 'primeng/inputtext';
import { FormsModule } from '@angular/forms';
import { Subscription } from 'rxjs';

// loader
import { LoadingComponent } from '../../shared/loading/loading.component';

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
    SkeletonModule,
    DialogModule,
    InputTextModule,
    FormsModule,
    LoadingComponent
  ],
  providers: [VendingDashboardViewModel],
  templateUrl: './vending-dashboard.component.html',
  styleUrls: ['./vending-dashboard.component.scss'],
})
export class VendingDashboardComponent implements OnInit, OnDestroy {

  // ⭐ added (optional mirror of vm.totalAmount)
  totalAmount: number = 0;

  constructor(
    public vm: VendingDashboardViewModel,
    private router: Router,
    private cartService: CartService
  ) {}

  showLoader = false;
  loading = true;
  products: any[] = [];

  activeIcon: 'profile' | 'cart' | null = null;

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


  ngOnInit(): void {
    this.vm.load();
    this.vm.products.forEach((p: any) => p.quantity = 0);

    // ⭐⭐⭐ ADDED — LOAD NAME FROM LOCAL STORAGE
    this.userName = localStorage.getItem('username');


    // 🟢 LIVE TOTAL PRICE AUTO UPDATE
    this.cartSub = this.cartService.items$.subscribe((items: any[]) => {

      this.vm.totalAmount = items.reduce(
        (sum: number, s: any) =>
          sum + Number(s.price) * Number(s.quantity || 0),
        0
      );

      this.totalAmount = this.vm.totalAmount;
    });

    setTimeout(() => {
      this.products = [
        { name: 'Energy Drink', price: 45, stock: 12, image: 'assets/redbull.png', color: '#1E40AF' },
        { name: 'Potato Chips', price: 30, stock: 8, image: 'assets/lays.png', color: '#DC2626' },
        { name: 'ChocolateBar', price: 25, stock: 10, image: 'assets/chocolate.png', color: '#7C3AED' },
        { name: 'Soda Can', price: 35, stock: 6, image: 'assets/coke.png', color: '#B91C1C' }
      ];
      
      this.vm.products.forEach((p: any) => p.quantity = 0);
      this.loading = false;
    }, 2000);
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

    this.cartService.addToCart(payload as any);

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
  }

  decreaseQty(item: any) {
    if (!item.quantity) return;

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
  }

  onQtyInput(item: any) {
    if (!item.quantity || item.quantity < 1) item.quantity = 1;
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
  }

  updateTotal() {
    this.vm.totalAmount = this.vm.selectedItems.reduce(
      (sum: number, s: any) =>
        sum + Number(s.product.price) * Number(s.quantity || 0),
      0
    );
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

    this.cartService.addToCart(payload as any);

    this.router.navigate(['/cart']);
  }

  goToCart() {
    this.router.navigate(['/cart']);
  }

  goToProfile() {
    this.router.navigate(['/profile']);
  }

  setActive(type: 'profile' | 'cart') {
    this.activeIcon = type;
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
      localStorage.setItem('username', this.user.name);
      this.userName = this.user.name;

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
    this.totalAmount = this.products.reduce((sum, p: any) =>
      sum + (Number(p.price) * Number(p.quantity || 0))
    , 0);
    console.log("TOTAL = ", this.totalAmount);
  }

}
