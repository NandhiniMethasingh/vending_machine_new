import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environment.development';

@Injectable({ providedIn: 'root' })
export class OrderService {
    orderId: any;

  private readonly BASE_URL = environment.API_BASE_URL;


  constructor(private http: HttpClient) {}

  /* ================= CREATE ORDER ================= */


  createOrder(payload: OrderCreateRequest): Observable<any> {
    return this.http.post(
      `${this.BASE_URL}/orders/create`,
      payload
    );
  }

  /* ================= GET ORDER BY ID ================= */

  getOrderById(orderId: number): Observable<any> {
    return this.http.get(
      `${this.BASE_URL}/orders/${orderId}`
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

  setOrderId(orderId: number) {
    this.orderId = orderId;
  }

  getOrderId() {
    return this.orderId;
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
