import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { VendingDashboardDto } from '../models/product.model';
import { ApiResponse, VendingDashboardResponse, VendingDashboardItem } from '../models/api-response.model';
import { environment } from '../../environment.development';

@Injectable({ providedIn: 'root' })
export class VendingService {
  private readonly baseUrl = environment.API_BASE_URL;
  private readonly baseUrl1 = 'http://localhost:8080/dispense';

  constructor(private http: HttpClient) {}

  // Legacy method for backward compatibility
 getDashboard(machineId: number = 1): Observable<VendingDashboardDto> {
  return this.getVendingMachineItems(machineId).pipe(
    map(response => ({
      machine: {
        id: response.data.machineId.toString(),
        location: 'Main Entrance',
        status: 'ACTIVE' as 'ACTIVE' | 'INACTIVE'
      },
      products: response.data.items.map(item => ({
        slotId: item.itemId.toString(),
        productId: item.itemId.toString(),
        name: item.itemName,
        price: item.price,
        stock: item.quantity,
        image: item.itemImageUrl || 'assets/placeholder.png',
        color: this.getColorForItem(item.itemCategory?.toString()),

        // ✅ REQUIRED UI FIELD
        uiQuantity: 0,

        // optional fields (safe defaults)
        itemAdded: false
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

// vending.service.ts
// sendVendCommand(payload: { slot_id: number; quantity: number }[], machineId: string) {
//   return this.http.post(
//     `${this.baseUrl}/vend`,
//     payload,
//     { params: { machine_id: machineId } }
//   );
// }

sendVendCommand(
  payload: { slot_id: number; quantity: number }[],
  machineId: string,
  orderId: number
) {
  return this.http.post(
    `${this.baseUrl}/vend`,
    payload,
    {
      params: {
        machine_id: machineId,
        orderId: orderId
      }
    }
  );
}

}