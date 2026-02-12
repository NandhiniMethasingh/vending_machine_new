import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class DispenseService {
  private readonly baseUrl = 'http://localhost:8080/api/v1';

  constructor(private http: HttpClient) {}

  sendDispenseRequest(payload: {
    sessionId: string;
    orderId: number;
    vmMchId: number;
    paymentReference: string;
  }): Observable<any> {
    return this.http.post(`${this.baseUrl}/dispense/vend`, payload);
  }

  checkDispenseStatus(orderId: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/dispense/status/${orderId}`);
  }
}
