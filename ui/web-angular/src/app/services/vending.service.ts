import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { VendingDashboardDto } from '../models/product.model';
import { AuthService } from './auth.service';
import { ProductService } from './product.service';

@Injectable({ providedIn: 'root' })
export class VendingService {
  private readonly baseUrl = 'http://localhost:8080/api/v1';

  constructor(
    private http: HttpClient,
    private authService: AuthService,
    private productService: ProductService
  ) {}

  getDashboard(machineId: number = 1): Observable<VendingDashboardDto> {
    return new Observable(observer => {
      // Get machine products
      this.productService.getMachineProducts(machineId).subscribe({
        next: (productResponse) => {
          const dashboard: VendingDashboardDto = {
            machine: {
              id: machineId.toString(),
              name: `Vending Machine ${machineId}`,
              serial: `VM-CHN-${String(machineId).padStart(3, '0')}`,
              location: 'Main Lobby',
              status: 'ACTIVE'
            },
            products: productResponse.products.map(product => ({
              slotId: product.slotId.toString(),
              productId: product.itemId.toString(),
              name: product.itemName,
              price: product.price,
              stock: product.availableQty,
              image: product.itemImageUrl || 'assets/default-product.png'
            }))
          };
          observer.next(dashboard);
          observer.complete();
        },
        error: (error) => {
          observer.error(error);
        }
      });
    });
  }

  // Legacy method for backward compatibility
  getDashboardLegacy(): Observable<VendingDashboardDto> {
    return this.getDashboard();
  }
}
