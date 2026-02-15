import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environment.development';

@Injectable({ providedIn: 'root' })
export class DispenseService {
  private readonly baseUrl = environment.API_BASE_URL;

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
