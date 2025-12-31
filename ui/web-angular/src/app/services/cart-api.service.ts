import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface CartInitResponse {
  cartId: number;
  sessionId: string;
  machineId: number;
  status: string;
  totalPieces?: number;
  totalAmount?: number;
  items?: any[];
}

export interface CartAddResponse {
  cartId: number;
  sessionId: string;
  machineId: number;
  totalPieces: number;
  totalAmount: number;
  status: string;
  items: Array<{
    itemId: number;
    itemName: string;
    quantity: number;
    unitPrice: number;
    totalAmount: number;
  }>;
}

export interface CartGetResponse {
  cartId: number;
  sessionId: string;
  machineId: number;
  totalPieces: number;
  totalAmount: number;
  status: string;
  items: Array<{
    itemId: number;
    itemName: string;
    quantity: number;
    unitPrice: number;
    totalAmount: number;
  }>;
}

@Injectable({
  providedIn: 'root'
})
export class CartApiService {
  private readonly baseUrl = 'http://localhost:8080/api/v1';

  constructor(private http: HttpClient) {}

  initializeCart(sessionId: string, machineId: number): Observable<CartInitResponse> {
    return this.http.post<CartInitResponse>(`${this.baseUrl}/cart/init`, {
      sessionId,
      machineId
    });
  }

  addToCart(cartId: number, itemId: number, quantity: number): Observable<CartAddResponse> {
    return this.http.post<CartAddResponse>(`${this.baseUrl}/cart/items/add`, {
      cartId,
      itemId,
      quantity
    });
  }

  getCart(cartId: number): Observable<CartGetResponse> {
    return this.http.get<CartGetResponse>(`${this.baseUrl}/cart/${cartId}`);
  }
}
