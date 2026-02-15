import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { isPlatformBrowser } from '@angular/common';
import { Observable, interval, of } from 'rxjs';
import { switchMap, takeWhile, map } from 'rxjs/operators';
import { OrderService, OrderCreateRequest } from './order.service';
import { environment } from '../../environment.development';

@Injectable({ providedIn: 'root' })
export class PaymentService {

  private readonly BASE_URL = environment.API_BASE_URL;
  private isBrowser = false;

  constructor(
    private http: HttpClient,
    private orderService: OrderService,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {
    this.isBrowser = isPlatformBrowser(this.platformId);
  }

  // ===============================
  // 🔐 INITIATE PAYMENT
  // ===============================
  initiatePayment(amount: number): Observable<any> {
    if (!this.isBrowser) return new Observable();

    const sessionId = localStorage.getItem('CART_SESSION_ID');

    return this.http.post(`${this.BASE_URL}/payment/initiate`, {
      sessionId,
      amount
    });
  }

  // ===============================
  // ✅ CONFIRM PAYMENT
  // ===============================
  confirmPayment(paymentId: string): Observable<any> {
    return this.http.post(`${this.BASE_URL}/payment/confirm`, {
      paymentId,
      status: 'SUCCESS'
    });
  }

  // ===============================
  // � CREATE ORDER AFTER PAYMENT
  // ===============================
  createOrderAfterPayment(orderData: OrderCreateRequest): Observable<any> {
    return this.orderService.createOrder(orderData);
  }

  // ===============================
  // �📊 CHECK PAYMENT STATUS
  // ===============================
  getPaymentStatus(orderId: number): Observable<any> {
    return this.http.get(`${this.BASE_URL}/payments/order/${orderId}`);
  }

  // ===============================
  // ⏳ POLL PAYMENT STATUS
  // ===============================
  pollPaymentStatus(orderId: number, maxAttempts: number = 30, intervalMs: number = 2000): Observable<any> {
    let attempts = 0;
    
    return interval(intervalMs).pipe(
      takeWhile(() => attempts < maxAttempts),
      switchMap(() => {
        attempts++;
        console.log(`🔍 PAYMENT POLL - Checking payment status, attempt ${attempts}/${maxAttempts}`);
        return this.getPaymentStatus(orderId);
      }),
      map(response => {
        console.log('🔍 PAYMENT POLL - Response:', response);
        return response;
      })
    );
  }
}