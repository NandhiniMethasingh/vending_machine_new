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
import { VendingService } from '../../services/vending.service';
import { AuthService } from '../../services/auth.service';
import { MessageService } from 'primeng/api';
import { ToastModule } from 'primeng/toast';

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
    ToastModule,

    DialogModule,
    InputTextModule,
    FormsModule
  ],
  providers: [VendingDashboardViewModel, MessageService],
  templateUrl: './vending-dashboard.component.html',
  styleUrls: ['./vending-dashboard.component.scss'],
})
export class VendingDashboardComponent implements OnInit {

  constructor(
    public vm: VendingDashboardViewModel,
    private router: Router,
    private cartService: CartService,
    private vendingService: VendingService,
    private authService: AuthService,
    private messageService: MessageService
  ) {}

  loading = true;
  machineId: number = 1;
  sessionId: string | null = null;
  cartId: number | null = null;

  activeIcon: 'profile' | 'cart' | null = null;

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
    this.addToCart(item);
  }

  decreaseQty(item: any) {
    if (!item.quantity || item.quantity <= 0) {
      return;
    }
    item.quantity--;
    // Note: Backend cart update would go here for quantity decrease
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
  }
}
