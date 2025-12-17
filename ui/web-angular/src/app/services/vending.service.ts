import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { VendingDashboardDto } from '../models/product.model';

@Injectable({ providedIn: 'root' })
export class VendingService {
  constructor(private http: HttpClient) {}

  getDashboard(): Observable<VendingDashboardDto> {
    // later you can replace this with real API
    return this.http.get<VendingDashboardDto>('assets/vending-dashboard.json');
  }
}
