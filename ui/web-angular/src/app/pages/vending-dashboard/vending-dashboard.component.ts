// import { Component, OnInit, OnDestroy, ChangeDetectorRef } from '@angular/core';
// import { CommonModule } from '@angular/common';
// import { Router, ActivatedRoute } from '@angular/router';
// import { VendingDashboardViewModel } from '../../viewmodels/vending-dashboard.viewmodel';
// import { CartService } from '../../services/cart.service';
// import { FormsModule } from '@angular/forms';
// import { Subscription } from 'rxjs';
// import { Button } from 'primeng/button';
// import { Card } from 'primeng/card';
// import { Dialog } from 'primeng/dialog';
// import { Avatar } from 'primeng/avatar';
// import { Divider } from 'primeng/divider';
// import { Badge } from 'primeng/badge';
// import { Skeleton } from 'primeng/skeleton';
// import { InputText } from 'primeng/inputtext';
// import { ProfileComponent } from '../../profile/profile.component';

// @Component({
//   selector: 'app-vending-dashboard',
//   standalone: true,
//   imports: [
//     CommonModule,
//     Button,
//     Card,
//     Dialog,
//     Avatar,
//     Divider,
//     Badge,
//     Skeleton,
//     InputText,
//     ProfileComponent,
//     FormsModule
//   ],
//   providers: [VendingDashboardViewModel],
//   templateUrl: './vending-dashboard.component.html',
//   styleUrls: ['./vending-dashboard.component.scss'],
// })
// export class VendingDashboardComponent implements OnInit, OnDestroy {

//   userName: string | null = null;
//   totalAmount = 0;
//   loading = true;
//   itemAdded: boolean = false;  
//   showProfileMenu = false;

//   private cartSub!: Subscription;

//   constructor(
//     public vm: VendingDashboardViewModel,
//     private router: Router,
//     private route: ActivatedRoute,
//     private cartService: CartService,
//     private cdr: ChangeDetectorRef
//   ) {}

//   ngOnInit(): void {

//     this.route.params.subscribe(params => {
//       const machineId = params['machineId'] ? +params['machineId'] : 1;
//       this.vm.load(machineId);
//       this.cartService.setMachine(machineId);
//       this.cartService.loadExistingCart(machineId);
//       console.log('Loaded machine ID:', machineId);
//     });

//     if (typeof localStorage !== 'undefined') {
//       this.userName = localStorage.getItem('userName'); // ✅ match login key
//       this.isLoggedIn = localStorage.getItem('isLoggedIn') === 'true';
//     }
    
// this.vm.products$.subscribe((products: any[]) => {

//   this.loading = false;

//   const cartItems = this.cartService.getCartItems();

//   if (products?.length) {

//     // 🔥 STEP 0 — SAVE ORIGINAL PRODUCTS (only first time)
//     if (!localStorage.getItem('vm_products')) {
//       localStorage.setItem('vm_products', JSON.stringify(products));
//     }

//     // 🔥 STEP 1 — Apply locally reduced stock
//     const storedProducts = JSON.parse(localStorage.getItem('vm_products') || '[]');

//     if (storedProducts.length) {
//       products.forEach(p => {
//         const saved = storedProducts.find((sp: any) => sp.productId === p.productId);
//         if (saved) {
//           p.stock = saved.stock;
//         }
//       });
//     }

//     // 🔥 STEP 2 — Sync cart qty
//     products.forEach(p => {

//       const cartItem = cartItems.find(
//         (ci: { product: { productId: any; }; }) =>
//           ci.product.productId === p.productId
//       );

//       if (cartItem) {
//         p.uiQuantity = cartItem.quantity;
//       } else if (p.uiQuantity === undefined) {
//         p.uiQuantity = 0;
//       }

//     });
//   }
//   this.vm.products = [...products];
//   this.cdr.detectChanges();
// });

// this.cartSub = this.cartService.items$.subscribe(items => {
//         // 🔥 SYNC PRODUCT STOCK + UI QUANTITY WITH CART
//       this.vm.products?.forEach((product: any) => {

//           const cartItem = items.find(
//             (ci: any) => ci.product.productId === product.productId
//           );

//           if (cartItem) {
//             product.uiQuantity = cartItem.quantity;
//           }

//         });

//       this.vm.selectedItems = items.map(item => ({
//         product: {
//           slotId: item.product.slotId,
//           productId: item.product.productId,
//           name: item.product.name,
//           price: item.product.price,
//           stock: item.product.stock,
//           image: item.product.image,
//           color: item.product.color,
//           uiQuantity: item.quantity
//         },
//         quantity: item.quantity,
//         slotId: item.slotId,
//         price: item.price,
//         name: item.name,
//         image: item.image,
//         color: item.color
//       }));

//       this.calculateDashboardTotal();
      
//     });

//   }
//   checkLoginState() {
//     if (typeof localStorage !== 'undefined') {
//       this.userName = localStorage.getItem('userName'); 
//       this.isLoggedIn = localStorage.getItem('isLoggedIn') === 'true';
//     }
//   }

//   /* ===============================
//      UI QUANTITY
//      =============================== */

//   increaseQty(item: any) {
//     if (!item.uiQuantity) {
//       item.uiQuantity = 0;
//     }

//     if (item.uiQuantity >= item.stock) {
//       return;
//     }

//     item.uiQuantity++;

//     // ✅ ADDED (sync UI → cart quantity)
//     item.quantity = item.uiQuantity;
//     this.calculateDashboardTotal();
    
//   }

//   decreaseQty(item: any) {
//     if (!item.uiQuantity || item.uiQuantity <= 0) {
//       return;
//     }

//     item.uiQuantity--;

//     // ✅ ADDED (sync UI → cart quantity)
//     item.quantity = item.uiQuantity;

//     this.cartService.updateQuantity(item.slotId, -1);

//     if (item.quantity < 0) item.quantity = 0;

//     const selected = this.vm.selectedItems.find(
//       (x: any) =>
//         x.product.productId === item.productId ||
//         x.product.slotId === item.slotId
//     );

//     if (selected) {
//       selected.quantity = item.quantity;

//       if (item.quantity === 0) {
//         this.vm.selectedItems = this.vm.selectedItems.filter(
//           (x: any) =>
//             x.product.productId !== item.productId &&
//             x.product.slotId !== item.slotId
//         );
//       }
//     }

//     this.calculateDashboardTotal();
//   }

//   onQtyInput(item: any) {
//     if (!item.uiQuantity || item.uiQuantity < 0) item.uiQuantity = 0;
//     if (item.uiQuantity > item.stock) item.uiQuantity = item.stock;

//     // ✅ ADDED (keep quantity synced)
//     item.quantity = item.uiQuantity;
//   }

//   /* ===============================
//      STOCK HELPERS
//      =============================== */

//   getAvailableStock(item: any): number {
//     const remaining = item.stock - (item.uiQuantity || 0);
//     return remaining < 0 ? 0 : remaining;
//   }

//   getStockClass(item: any): string {
//     const remaining = item.stock - (item.uiQuantity || 0);

//     if (remaining <= 0) return 'stock-red';
//     if (remaining < 5) return 'stock-orange';
//     return 'stock-green';
//   }

//  addToCart(item: any) {
//    const qty = item.uiQuantity && item.uiQuantity > 0 ? item.uiQuantity : 1;

//   this.cartService.addToCart(
//    {
//      product: {
//        slotId: item.slotId,
//        productId: item.productId,
//        name: item.name,
//        price: Number(item.price),
//        stock: item.stock,
//        image: item.image,
//        color: item.color,
//        uiQuantity: item.uiQuantity
//      },
//      quantity: qty,
//      slotId: item.slotId,
//      price: item.price,
//      name: item.name,
//      image: item.image,
//      color: item.color
//    },
//     Number(this.vm.machine?.id) || 0
//  );

//     item.uiQuantity = qty;
//     item.quantity = qty;

//    // ✅ PER-PRODUCT feedback
//    item.itemAdded = true;

//    setTimeout(() => {
//      item.itemAdded = false;
//    }, 2000);
//  }

//   goToCart() {
//     this.router.navigate(['/cart']);
//   }

//   buyNow(item: any) {
//     this.addToCart(item);
//     this.router.navigate(['/cart']);
//   }

//   calculateDashboardTotal() {
//   this.totalAmount = (this.vm.products || []).reduce(
//     (sum: number, p: any) =>
//       sum + Number(p.price) * Number(p.uiQuantity || 0),
//     0
//   );
//   }
//   goToProduct(product: any) {
//   this.router.navigate(['/products', product.productId]);
// }

//   ngOnDestroy(): void {
//     if (this.cartSub) {
//       this.cartSub.unsubscribe();
//     }
//   }

//   trackByProductId(index: number, product: any): string {
//     return product.productId;
//   }
//   goToSignup() {
//   this.router.navigate(['/create-account']);
// }
//   goLogin() {
//     this.router.navigate(['/login']);
//   }
// isLoggedIn = false;

// toggleProfileMenu() {
//   this.showProfileMenu = !this.showProfileMenu;
// }
//   goToProfile() {
//     this.router.navigate(['/profile']);
//   }

// }


import { Component, OnInit, OnDestroy, ChangeDetectorRef } from '@angular/core';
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
import { ProfileComponent } from '../../profile/profile.component';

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
    ProfileComponent,
    FormsModule
  ],
  providers: [VendingDashboardViewModel],
  templateUrl: './vending-dashboard.component.html',
  styleUrls: ['./vending-dashboard.component.scss'],
})
export class VendingDashboardComponent implements OnInit, OnDestroy {

  userName: string | null = null;
  isLoggedIn = false;
  totalAmount = 0;
  loading = true;
  showProfileMenu = false;

  private cartSub!: Subscription;

  constructor(
    public vm: VendingDashboardViewModel,
    private router: Router,
    private route: ActivatedRoute,
    private cartService: CartService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    this.route.params.subscribe(params => {

      const machineId = params['machineId'] ? +params['machineId'] : 1;

      this.vm.load(machineId);
      this.cartService.setMachine(machineId);
      this.cartService.loadExistingCart(machineId);

      console.log('Loaded machine ID:', machineId);
    });

    if (typeof localStorage !== 'undefined') {
      this.userName = localStorage.getItem('userName');
      this.isLoggedIn = localStorage.getItem('isLoggedIn') === 'true';
    }

    /* ===============================
       PRODUCT STREAM
       =============================== */

    this.vm.products$.subscribe((products: any[]) => {

      this.loading = false;

      const cartItems = this.cartService.getCartItems();

      if (products?.length) {

        products.forEach(p => {

          const cartItem = cartItems.find(
            (ci: any) => ci.product.productId === p.productId
          );

          if (cartItem) {
            p.uiQuantity = cartItem.quantity;
          } else if (p.uiQuantity === undefined) {
            p.uiQuantity = 0;
          }

        });

      }

      this.vm.products = [...products];
      this.cdr.detectChanges();

    });

    /* ===============================
       CART SUBSCRIPTION
       =============================== */

    this.cartSub = this.cartService.items$.subscribe(items => {

      this.vm.products?.forEach((product: any) => {

        const cartItem = items.find(
          (ci: any) => ci.product.productId === product.productId
        );

        if (cartItem) {
          product.uiQuantity = cartItem.quantity;
        }

      });

      this.vm.selectedItems = items.map(item => ({
        product: {
          slotId: item.product.slotId,
          productId: item.product.productId,
          name: item.product.name,
          price: item.product.price,
          stock: item.product.stock,
          image: item.product.image,
          color: item.product.color,
          uiQuantity: item.quantity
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
     QUANTITY CONTROLS
     =============================== */

  increaseQty(item: any) {

    if (!item.uiQuantity) item.uiQuantity = 0;

    if (item.uiQuantity >= item.stock) return;

    item.uiQuantity++;
    item.quantity = item.uiQuantity;

    this.calculateDashboardTotal();

  }

  decreaseQty(item: any) {

    if (!item.uiQuantity || item.uiQuantity <= 0) return;

    item.uiQuantity--;
    item.quantity = item.uiQuantity;

    this.cartService.updateQuantity(item.slotId, -1);

    if (item.quantity < 0) item.quantity = 0;

    this.calculateDashboardTotal();

  }

  onQtyInput(item: any) {

    if (!item.uiQuantity || item.uiQuantity < 0) item.uiQuantity = 0;
    if (item.uiQuantity > item.stock) item.uiQuantity = item.stock;

    item.quantity = item.uiQuantity;

  }

  /* ===============================
     STOCK HELPERS
     =============================== */

  getAvailableStock(item: any): number {

    const remaining = item.stock - (item.uiQuantity || 0);
    return remaining < 0 ? 0 : remaining;

  }

  getStockClass(item: any): string {

    const remaining = item.stock - (item.uiQuantity || 0);

    if (remaining <= 0) return 'stock-red';
    if (remaining < 5) return 'stock-orange';
    return 'stock-green';

  }

  /* ===============================
     CART ACTIONS
     =============================== */

  addToCart(item: any) {

    const qty = item.uiQuantity && item.uiQuantity > 0 ? item.uiQuantity : 1;

    this.cartService.addToCart(
      {
        product: {
          slotId: item.slotId,
          productId: item.productId,
          name: item.name,
          price: Number(item.price),
          stock: item.stock,
          image: item.image,
          color: item.color,
          uiQuantity: item.uiQuantity
        },
        quantity: qty,
        slotId: item.slotId,
        price: item.price,
        name: item.name,
        image: item.image,
        color: item.color
      },
      Number(this.vm.machine?.id) || 0
    );

    item.uiQuantity = qty;
    item.quantity = qty;

    item.itemAdded = true;

    setTimeout(() => {
      item.itemAdded = false;
    }, 2000);

  }

  goToCart() {
    this.router.navigate(['/cart']);
  }

  buyNow(item: any) {
    this.addToCart(item);
    this.router.navigate(['/cart']);
  }

  calculateDashboardTotal() {

    this.totalAmount = (this.vm.products || []).reduce(
      (sum: number, p: any) =>
        sum + Number(p.price) * Number(p.uiQuantity || 0),
      0
    );

  }

  goToProduct(product: any) {
    this.router.navigate(['/products', product.productId]);
  }

  goToSignup() {
    this.router.navigate(['/create-account']);
  }

  goLogin() {
    this.router.navigate(['/login']);
  }

  toggleProfileMenu() {
    this.showProfileMenu = !this.showProfileMenu;
  }

  goToProfile() {
    this.router.navigate(['/profile']);
  }

  trackByProductId(index: number, product: any): string {
    return product.productId;
  }

  ngOnDestroy(): void {

    if (this.cartSub) {
      this.cartSub.unsubscribe();
    }

  }

}