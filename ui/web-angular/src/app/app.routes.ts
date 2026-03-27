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
import { LoadingComponent } from './shared/loading/loading.component';
import { PaymentSuccessComponent } from './pages/payment-success/payment-success.component';
import { PaymentComponent } from './pages/payment/payment.component';
import { VendingSuccessComponent } from './pages/vending-success/vending-success.component';
import { LoginPageComponent } from './login-page/login-page.component';
import { PaymentFailedComponent } from './payment-failed/payment-failed.component';
import { TapToVendComponent } from './tap-to-vend/tap-to-vend.component';

// export const routes: Routes = [
  
//   // redirect home → dashboard
//   { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
//    { path: 'loading', component: LoadingComponent },
//    { path: 'payment-success', component: PaymentSuccessComponent },

//   // guarded vending page
//   {
//     path: 'vending-dashboard',
//     loadComponent: () =>
//       import('./pages/vending-dashboard/vending-dashboard.component')
//         .then(m => m.VendingDashboardComponent),

//     canActivate: [
//       () => {
//         if (isOtpVerified()) return true;

//         const router = inject(Router);
//         router.navigateByUrl('/');
//         return false;
//       }
//     ]
//   },

//   // NOT GUARDED dashboard inside layout
//   {
//     path: '',
//     component: AppLayoutComponent,
//     children: [
//       {
//         path: 'dashboard',
//         loadComponent: () =>
//           import('./pages/vending-dashboard/vending-dashboard.component')
//             .then(m => m.VendingDashboardComponent)
//       },
//       {
//         path: 'dashboard/:machineId',
//         loadComponent: () =>
//           import('./pages/vending-dashboard/vending-dashboard.component')
//             .then(m => m.VendingDashboardComponent)
//       }
//     ]
//   },

//   { path: 'products', component: ProductsComponent },
//   { path: 'create-account', component: CreateAccountComponent },
//   { path: 'profile', component: ProfileComponent },
//   { path: 'cart', component: CartComponent },

//   { path: '**', redirectTo: 'dashboard' }
// ];

export const routes: Routes = [

  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'loading', component: LoadingComponent },
  { path: 'payment', component: PaymentComponent },
  { path: 'payment-success', component: PaymentSuccessComponent },
  { path: 'vending-success', component: VendingSuccessComponent },
  { path: 'payment-failed', component: PaymentFailedComponent },
  { path: 'tap-to-vend', component: TapToVendComponent },

  { path: 'login', component: LoginPageComponent },
  { path: 'create-account', component: CreateAccountComponent },
  { path: 'loading', component: LoadingComponent },
  { path: 'payment-success', component: PaymentSuccessComponent },

  {
    path: '',
    component: AppLayoutComponent,
   children: [

  {
    path: 'dashboard',
    loadComponent: () =>
      import('./pages/vending-dashboard/vending-dashboard.component')
        .then(m => m.VendingDashboardComponent)
  },

  {
    path: 'dashboard/:machineId',
    loadComponent: () =>
      import('./pages/vending-dashboard/vending-dashboard.component')
        .then(m => m.VendingDashboardComponent)
  },

  {
    path: 'machines',
    loadComponent: () =>
      import('./pages/vending-dashboard/vending-dashboard.component')
        .then(m => m.VendingDashboardComponent)
  },

  {
    path: 'machines/:machineId',
    loadComponent: () =>
      import('./pages/vending-dashboard/vending-dashboard.component')
        .then(m => m.VendingDashboardComponent)
  }

] },  ]
