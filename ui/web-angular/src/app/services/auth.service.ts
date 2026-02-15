import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../environment.development';

@Injectable({ providedIn: 'root' })
export class AuthService {


  private readonly BASE_URL = environment.API_BASE_URL;

  constructor(private http: HttpClient) {}

  // ✅ LOGIN
  login(payload: { email: string; password: string }) {
    return this.http.post(
      `${this.BASE_URL}/auth/login`,
      payload,
      { withCredentials: true }   // IMPORTANT for cookies
    );
  }

  // ✅ LOGOUT
  logout() {
    return this.http.post(
      `${this.BASE_URL}/auth/logout`,
      {},
      { withCredentials: true }   // IMPORTANT for cookies
    );
  }
}
