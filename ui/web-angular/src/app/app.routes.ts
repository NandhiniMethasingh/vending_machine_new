import { Routes } from '@angular/router';
import { VendingDashboardComponent } from './pages/vending-dashboard/vending-dashboard.component';
import { CartComponent } from './cart/cart.component';
import { ProfileComponent } from './profile/profile.component';
import { AppLayoutComponent } from './layout/layout.component';
import { CreateAccountComponent } from './create-account/create-account.component';
import { ProductsComponent } from './products/products.component';
import { NgModule } from '@angular/core';
import { RouterModule } from '@angular/router';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { isOtpVerified } from './app.config';

export const routes: Routes = [
  
  // redirect home → dashboard
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },

  // guarded vending page
  {
    path: 'vending-dashboard',
    loadComponent: () =>
      import('./pages/vending-dashboard/vending-dashboard.component')
        .then(m => m.VendingDashboardComponent),

    canActivate: [
      () => {
        if (isOtpVerified()) return true;

        const router = inject(Router);
        router.navigateByUrl('/');
        return false;
      }
    ]
  },

  // NOT GUARDED dashboard inside layout
  {
    path: '',
    component: AppLayoutComponent,
    children: [
      {
        path: 'dashboard',
        loadComponent: () =>
          import('./pages/vending-dashboard/vending-dashboard.component')
            .then(m => m.VendingDashboardComponent)
      }
    ]
  },

  { path: 'products', component: ProductsComponent },
  { path: 'create-account', component: CreateAccountComponent },
  { path: 'profile', component: ProfileComponent },
  { path: 'cart', component: CartComponent },

  { path: '**', redirectTo: 'dashboard' }
];
