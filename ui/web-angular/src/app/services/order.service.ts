import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class OrderService {

  private readonly BASE_URL = 'http://172.16.123.108:8080/api/v1';

  constructor(private http: HttpClient) {}

  /* ================= CREATE ORDER ================= */

  createOrder(payload: OrderCreateRequest): Observable<any> {
    return this.http.post(
      `${this.BASE_URL}/orders/create`,
      payload
    );
  }

  /* ================= UPDATE PAID STATUS ================= */

  updatePaidStatus(
    orderId: number,
    paidStatus: number,
    paymentReference?: string
  ) {
    return this.http.put(
      `${this.BASE_URL}/order/${orderId}/paid-status`,
      { paidStatus, paymentReference }
    );
  }

  /* ================= UPDATE ORDER STATUS ================= */

  updateOrderStatus(orderId: number, status: number) {
    return this.http.put(
      `${this.BASE_URL}/order/${orderId}/status`,
      { status }
    );
  }
}

/* ================= TYPES ================= */

export interface OrderCreateRequest {
  sessionId: string;
  vmMchId: number;
  cartId: number;
  paidStatus: number;
  totalQuantity: number;
  totalAmount: number;
  status: number;
  paymentReference?: string;
  items: OrderItemRequest[];
}

export interface OrderItemRequest {
  itemId: number;
  itemStatus: number;
  unitPrice: number;
  totalQuantity: number;
  totalAmount: number;
}
