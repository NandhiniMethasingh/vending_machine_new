import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, map } from 'rxjs/operators';
import { environment } from '../../../environments/environment';
import { API_CONSTANTS } from '../../core/constants/api.constants';
import { LoginModel } from '../models/login.model';
import { RegisterModel } from '../models/register.model';
import { User, AuthResponse } from '../models/user.model';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private apiUrl = `${environment.apiUrl}/${environment.apiVersion}`;

  constructor(private http: HttpClient) {}

  login(payload: LoginModel): Observable<User> {
    const headers = new HttpHeaders({ 'Content-Type': 'application/json' });
    
    return this.http.post<AuthResponse>(
      `${this.apiUrl}${API_CONSTANTS.LOGIN}`,
      { email: payload.username, password: payload.password },
      { headers }
    ).pipe(
      map(response => {
        let user: User | null = null;
        
        // Handle direct response (like Flutter expects)
        if (response.token && response.email) {
          user = {
            id: response.id || '',
            name: response.name || '',
            email: response.email,
            token: response.token
          };
        }
        // Handle wrapped response (success/data)
        else if (response.success === true && response.data) {
          user = response.data;
          user.token = response.token || user.token;
        }
        // Handle alternative wrapped response (success/user)
        else if (response.success === true && response.user) {
          user = response.user;
          user.token = response.token || user.token;
        }
        
        if (user) {
          this._persistUser(user);
          return user;
        }
        
        throw new Error(response.message || response.error || 'Login failed');
      }),
      catchError(error => {
        console.error('Login error:', error);
        const message = error.error?.message || error.error?.error || 'Login failed';
        return throwError(() => message);
      })
    );
  }

  register(payload: RegisterModel): Observable<User> {
    const headers = new HttpHeaders({ 'Content-Type': 'application/json' });
    
    return this.http.post<AuthResponse>(
      `${this.apiUrl}${API_CONSTANTS.REGISTER}`,
      {
        name: payload.username,
        email: payload.email,
        password: payload.password,
        mobile: payload.mobile
      },
      { headers }
    ).pipe(
      map(response => {
        let user: User | null = null;
        
        // Handle direct response (like Flutter expects)
        if (response.token && response.email) {
          user = {
            id: response.id || '',
            name: response.name || '',
            email: response.email,
            token: response.token
          };
        }
        // Handle wrapped response (success/data)
        else if (response.success === true && response.data) {
          user = response.data;
          user.token = response.token || user.token;
        }
        // Handle alternative wrapped response (success/user)
        else if (response.success === true && response.user) {
          user = response.user;
          user.token = response.token || user.token;
        }
        
        if (user) {
          this._persistUser(user);
          return user;
        }
        
        throw new Error(response.message || response.error || 'Registration failed');
      }),
      catchError(error => {
        console.error('Registration error:', error);
        const message = error.error?.message || error.error?.error || 'Registration failed';
        return throwError(() => message);
      })
    );
  }

  logout(): void {
    localStorage.removeItem(API_CONSTANTS.AUTH_TOKEN_KEY);
    localStorage.removeItem(API_CONSTANTS.USER_DATA_KEY);
  }

  isLoggedIn(): boolean {
    return !!localStorage.getItem(API_CONSTANTS.AUTH_TOKEN_KEY);
  }

  getToken(): string | null {
    return localStorage.getItem(API_CONSTANTS.AUTH_TOKEN_KEY);
  }

  getCurrentUser(): User | null {
    const userData = localStorage.getItem(API_CONSTANTS.USER_DATA_KEY);
    return userData ? JSON.parse(userData) : null;
  }

  private _persistUser(user: User): void {
    localStorage.setItem(API_CONSTANTS.USER_DATA_KEY, JSON.stringify(user));
    if (user.token) {
      localStorage.setItem(API_CONSTANTS.AUTH_TOKEN_KEY, user.token);
    }
  }
}
