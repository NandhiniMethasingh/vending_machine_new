import { Routes } from '@angular/router';
import { VendingDashboardComponent } from './pages/vending-dashboard/vending-dashboard.component';
import { CartComponent } from './cart/cart.component';
import { ProfileComponent } from './profile/profile.component';
import { AppLayoutComponent } from './layout/layout.component';
import { CreateAccountComponent } from './create-account/create-account.component';
import { ProductsComponent } from './products/products.component';

export const routes: Routes = [
    
        {
    path: 'products',
    component: ProductsComponent
  },
      {    
        path: 'create-account',
        component: CreateAccountComponent
      },
    {path: '',component: AppLayoutComponent,children: [
      {
        path: '',
        redirectTo: 'dashboard',
        pathMatch: 'full'
      },
      {
        path: 'dashboard',
        loadComponent: () =>
          import('./pages/vending-dashboard/vending-dashboard.component')
            .then(m => m.VendingDashboardComponent)
          
        
      } ]
    },
  { path: 'profile', component: ProfileComponent },
  { path: 'cart', component: CartComponent },
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: VendingDashboardComponent },
  { path: '**', redirectTo: 'dashboard' }
];
