import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  private readonly baseUrl = 'http://localhost:8080/api/v1';

  constructor(private http: HttpClient) {}

  getMachineProducts(machineId: number): Observable<{
    products: Array<{
      slotId: number;
      itemId: number;
      itemName: string;
      itemDescription: string;
      itemImageUrl: string;
      price: number;
      availableQty: number;
    }>;
  }> {
    return this.http.get<any>(`${this.baseUrl}/machines/${machineId}/products`);
  }
}
