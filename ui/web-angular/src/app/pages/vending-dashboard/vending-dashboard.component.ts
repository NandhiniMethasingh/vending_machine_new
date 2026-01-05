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


/* POPUP MODULES */
import { DialogModule } from 'primeng/dialog';
import { InputTextModule } from 'primeng/inputtext';
import { FormsModule } from '@angular/forms';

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
    FormsModule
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

  loading = true;
  products: any[] = [];

  activeIcon: 'profile' | 'cart' | null = null;

  /* USER POPUP */
  showUserPopup: boolean = true;
  user = { name: '', contact: '' };
  userIdentifier: string = '';
  isSubmitted: boolean = false;

  /* OTP POPUP */
  showVerifyOtpPopup: boolean = false;
  generatedOtp: string = '';
  enteredOtp: string = '';

  ngOnInit(): void {
    this.vm.load();

    setTimeout(() => {
      this.products = [
        { name: 'Energy Drink', price: 45, stock: 12, image: 'assets/redbull.png', color: '#1E40AF' },
        { name: 'Potato Chips', price: 30, stock: 8, image: 'assets/lays.png', color: '#DC2626' },
        { name: 'ChocolateBar', price: 25, stock: 10, image: 'assets/chocolate.png', color: '#7C3AED' },
        { name: 'Soda Can', price: 35, stock: 6, image: 'assets/coke.png', color: '#B91C1C' }
      ];
      this.loading = false;
    }, 2000);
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

    this.vm.totalAmount = this.vm.selectedItems.reduce(
      (sum: number, s: any) =>
        sum + (Number(s.product.price) || 0) * (s.quantity || 0),
      0
    );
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

    this.updateTotal();
  }

  decreaseQty(item: any) {
    if (!item.quantity) {
      return;
    }

    item.quantity--;
    this.cartService.updateQuantity(item.slotId, -1);

    if (item.quantity < 0) {
      item.quantity = 0;
    }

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

    this.updateTotal();
  }

  updateTotal() {
    this.vm.totalAmount = this.vm.selectedItems.reduce(
      (sum: number, s: any) =>
        sum + Number(s.product.price) * Number(s.quantity),
      0
    );
  }

  /* ⭐ NEW — BUY NOW CLICK HANDLER */
  buyNow(item: any) {
    console.log('Buy Now clicked:', item);

    // 👉 We will add actual behavior after you choose:
    // A) direct checkout
    // B) add to cart & open cart
    // C) open payment screen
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

    if (!this.user.name || !this.userIdentifier) {
      return;
    }

    this.user.contact = this.userIdentifier;

    this.generatedOtp = Math.floor(100000 + Math.random() * 900000).toString();

    console.log("OTP Sent = " + this.generatedOtp);

    this.showUserPopup = false;
    this.showVerifyOtpPopup = true;
  }

  verifyOtp() {
    if (this.enteredOtp === this.generatedOtp) {

      alert("OTP Verified Successfully");

      this.showVerifyOtpPopup = false;

      this.router.navigate(['/dashboard']);

    } else {
      alert("Invalid OTP");
    }
  }

  resendOtp() {
    this.generatedOtp = Math.floor(100000 + Math.random() * 900000).toString();
    console.log("Resent OTP = " + this.generatedOtp);
    alert("OTP Resent");
  }
}
