import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { isPlatformBrowser } from '@angular/common';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class PaymentService {

  private readonly BASE_URL = 'http://172.16.123.108:8080/api/v1';
  private isBrowser = false;

  constructor(
    private http: HttpClient,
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
}