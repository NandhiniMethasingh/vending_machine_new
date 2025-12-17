import { Routes } from '@angular/router';
import { VendingDashboardComponent } from './pages/vending-dashboard/vending-dashboard.component';
import { CartComponent } from './cart/cart.component';
export const routes: Routes = [

  { path: 'cart', component: CartComponent },
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: VendingDashboardComponent },
  { path: '**', redirectTo: 'dashboard' }
];
