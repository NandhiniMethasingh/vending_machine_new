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
<<<<<<< HEAD
=======
import { VendingService } from '../../services/vending.service';
import { AuthService } from '../../services/auth.service';
import { MessageService } from 'primeng/api';
import { ToastModule } from 'primeng/toast';

/* POPUP MODULES */
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
import { DialogModule } from 'primeng/dialog';
import { InputTextModule } from 'primeng/inputtext';
import { FormsModule } from '@angular/forms';
import { Subscription } from 'rxjs';
import { LayoutService } from '../../services/layout.service';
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
<<<<<<< HEAD
=======
    ToastModule,

>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
    DialogModule,
    InputTextModule,
    FormsModule,
    LoadingComponent
  ],
  providers: [VendingDashboardViewModel, MessageService],
  templateUrl: './vending-dashboard.component.html',
  styleUrls: ['./vending-dashboard.component.scss'],
})
export class VendingDashboardComponent implements OnInit, OnDestroy {

  totalAmount: number = 0;

  // ⭐ ADDED — local cart mirror (used by addToCart)
  cartItems: any[] = [];

  constructor(
    public layoutService: LayoutService,
    public vm: VendingDashboardViewModel,
    private router: Router,
    private cartService: CartService,
    private vendingService: VendingService,
    private authService: AuthService,
    private messageService: MessageService
  ) {}

  showLoader = false;
  loading = true;
  machineId: number = 1;
  sessionId: string | null = null;
  cartId: number | null = null;

  activeIcon: 'profile' | 'cart' | null = null;

<<<<<<< HEAD
  showUserPopup = true;
  user = { name: '', contact: '' };
  userIdentifier = '';
  isSubmitted = false;

  showVerifyOtpPopup = false;
  generatedOtp = '';
  enteredOtp = '';

  private cartSub!: Subscription;

  userName: string | null = null;

  ngOnInit(): void {
    this.vm.load();
    this.vm.products.forEach((p: any) => p.quantity = 0);

    this.userName = localStorage.getItem('username');

    // ⭐ ADDED — keep local cartItems in sync with CartService
    this.cartSub = this.cartService.items$.subscribe((items: any[]) => {
      this.cartItems = [...items];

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

  addToCart(product: any) {
    const existingItem = this.cartItems.find(
      item => item.id === product.id
=======
  /* USER POPUP */
  showUserPopup: boolean = true;
  user = { name: '', email: '' };
  isSubmitted: boolean = false;

  ngOnInit(): void {
    this.vm.load();
    this.checkExistingSession();
    this.loadDashboard();
  }

  checkExistingSession() {
    // Check if we're in browser environment
    if (typeof window === 'undefined' || typeof localStorage === 'undefined') {
      return;
    }

    const storedSessionId = localStorage.getItem('sessionId');
    const storedCartId = localStorage.getItem('cartId');
    const storedMachineId = localStorage.getItem('machineId');
    const storedUser = localStorage.getItem('user');

    if (storedSessionId && storedCartId && storedMachineId && storedUser) {
      this.sessionId = storedSessionId;
      this.cartId = parseInt(storedCartId);
      this.machineId = parseInt(storedMachineId);
      this.user = JSON.parse(storedUser);
      this.showUserPopup = false;
    }
  }

  loadDashboard() {
    this.vendingService.getDashboard(this.machineId).subscribe({
      next: (dashboard) => {
        this.vm.products = dashboard.products.map(product => ({
          ...product,
          quantity: 0
        }));
        this.loading = false;
      },
      error: (error) => {
        console.error('Failed to load dashboard:', error);
        this.messageService.add({
          severity: 'error',
          summary: 'Error',
          detail: 'Failed to load products'
        });
        this.loading = false;
      }
    });
  }

  addToCart(item: any) {
    if (!this.sessionId || !this.cartId) {
      this.messageService.add({
        severity: 'warn',
        summary: 'Session Required',
        detail: 'Please register to start shopping'
      });
      return;
    }

    const itemId = parseInt(item.productId);
    this.cartService.addToCart(itemId, 1).subscribe({
      next: (cart) => {
        this.messageService.add({
          severity: 'success',
          summary: 'Added to Cart',
          detail: `${item.name} added to cart`
        });
        this.updateLocalCart(item);
      },
      error: (error) => {
        console.error('Failed to add to cart:', error);
        this.messageService.add({
          severity: 'error',
          summary: 'Error',
          detail: 'Failed to add item to cart'
        });
      }
    });
  }

  private updateLocalCart(item: any) {
    const idx = this.vm.selectedItems.findIndex(
      (s: any) =>
        s.product.productId === item.productId ||
        s.product.slotId === item.slotId
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
    );

    if (existingItem) {
      existingItem.quantity += 1;
    } else {
      this.cartItems.push({
        ...product,
        quantity: 1
      });
    }

    // ⭐ ADDED — reflect change to CartService
    this.cartService.items$.next(this.cartItems);

    this.calculateTotal();
  }

  increaseQty(item: any) {
    if (!item.quantity) item.quantity = 0;
    item.quantity++;
<<<<<<< HEAD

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

    if (selected) selected.quantity = item.quantity;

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
=======
    this.addToCart(item);
  }

  decreaseQty(item: any) {
    if (!item.quantity || item.quantity <= 0) {
      return;
    }
    item.quantity--;
    // Note: Backend cart update would go here for quantity decrease
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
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

<<<<<<< HEAD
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
=======
  logout() {
    this.cartService.clearSession();
    this.sessionId = null;
    this.cartId = null;
    this.user = { name: '', email: '' };
    this.showUserPopup = true;
    this.vm.selectedItems = [];
    this.vm.totalAmount = 0;
    
    // Clear localStorage
    if (typeof window !== 'undefined' && typeof localStorage !== 'undefined') {
      localStorage.removeItem('sessionId');
      localStorage.removeItem('cartId');
      localStorage.removeItem('machineId');
      localStorage.removeItem('user');
    }
    
    this.messageService.add({
      severity: 'success',
      summary: 'Logged Out',
      detail: 'You have been successfully logged out'
    });
  }

  /* REGISTER USER */
  registerUser() {
    this.isSubmitted = true;

    if (!this.user.name || !this.user.email) {
      console.log('Validation failed:', { name: this.user.name, email: this.user.email });
      return;
    }

    const machineSerial = `VM-CHN-${String(this.machineId).padStart(3, '0')}`;
    const userData = {
      name: this.user.name,
      email: this.user.email,
      machineSerial: machineSerial
    };
    
    console.log('Attempting registration with:', userData);
    
    this.authService.registerTempUser(userData).subscribe({
      next: (response) => {
        console.log('Registration successful:', response);
        this.sessionId = response.sessionId;
        this.machineId = response.machineId;
        
        // Initialize cart
        this.cartService.initializeCart(this.sessionId, this.machineId).subscribe({
          next: (cart) => {
            console.log('Cart initialized:', cart);
            this.cartId = cart.cartId;
            
            // Store session data in localStorage
            if (typeof window !== 'undefined' && typeof localStorage !== 'undefined') {
              if (this.sessionId) {
                localStorage.setItem('sessionId', this.sessionId);
              }
              if (this.cartId) {
                localStorage.setItem('cartId', this.cartId.toString());
              }
              localStorage.setItem('machineId', this.machineId.toString());
              localStorage.setItem('user', JSON.stringify(this.user));
            }
            
            this.showUserPopup = false;
            this.messageService.add({
              severity: 'success',
              summary: 'Welcome!',
              detail: `Welcome ${this.user.name}! You can now start shopping.`
            });
          },
          error: (error) => {
            console.error('Failed to initialize cart:', error);
            this.messageService.add({
              severity: 'error',
              summary: 'Error',
              detail: 'Failed to initialize shopping cart'
            });
          }
        });
      },
      error: (error) => {
        console.error('Registration failed:', error);
        this.messageService.add({
          severity: 'error',
          summary: 'Registration Failed',
          detail: `Failed to register: ${error.message || 'Unknown error'}`
        });
      }
    });
>>>>>>> e9ec18aa52342512705495cdbea46dc19a19a2c2
  }

  calculateDashboardTotal() {
    this.totalAmount = this.products.reduce(
      (sum, p: any) =>
        sum + Number(p.price) * Number(p.quantity || 0),
      0
    );
    console.log('TOTAL = ', this.totalAmount);
  }

  // ⭐ ADDED — used by addToCart()
  calculateTotal() {
    this.totalAmount = this.cartItems.reduce(
      (sum, item) =>
        sum + Number(item.price) * Number(item.quantity || 0),
      0
    );
  }
    menuOpen = false;

  toggleMenu() {
    this.menuOpen = !this.menuOpen;
  }
  goToProducts() {
    this.menuOpen = false;

    setTimeout(() => {
      this.router.navigate(['/products']);
    }, 50);
}
}
