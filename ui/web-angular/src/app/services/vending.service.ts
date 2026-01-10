import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { VendingDashboardDto } from '../models/product.model';
import { ApiResponse, VendingDashboardResponse, VendingDashboardItem } from '../models/api-response.model';

@Injectable({ providedIn: 'root' })
export class VendingService {
  private readonly baseUrl = 'http://localhost:8080/api/v1';

  constructor(private http: HttpClient) {}

  // Legacy method for backward compatibility
  getDashboard(machineId: number = 1): Observable<VendingDashboardDto> {
    // Keep this for backward compatibility but use real API
    return this.getVendingMachineItems(machineId).pipe(
      map((response: ApiResponse<VendingDashboardResponse>) => ({
        machine: {
          id: response.data.machineId.toString(),
          location: 'Main Entrance', // Default location since not provided by API
          status: 'ACTIVE' as 'ACTIVE' | 'INACTIVE'
        },
        products: response.data.items.map((item: VendingDashboardItem) => ({
          slotId: item.itemId.toString(),
          productId: item.itemId.toString(),
          name: item.itemName,
          price: item.price,
          stock: item.quantity,
          image: item.itemImageUrl || 'assets/placeholder.png',
          color: this.getColorForItem(item.itemCategory.toString())
        }))
      }))
    );
  }

  // New API integration method
  getVendingMachineItems(machineId: number): Observable<ApiResponse<VendingDashboardResponse>> {
    return this.http.get<ApiResponse<VendingDashboardResponse>>(`${this.baseUrl}/dashboard/machine/${machineId}`);
  }

  // Helper method to assign colors to items
  private getColorForItem(category?: string): string {
    const colors = ['#1E40AF', '#DC2626', '#7C3AED', '#B91C1C', '#059669', '#D97706'];
    const index = category ? category.length % colors.length : 0;
    return colors[index];
  }
}
