import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { delay, tap } from 'rxjs/operators';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private _tokenKey = 'auth_token';
  constructor(private http: HttpClient) {}

  // NOTE: In production use HttpOnly secure cookies from server. This mock stores token in localStorage only for UI testing.
  login(username: string, password: string): Observable<any> {
    // For local UI testing we return an immediate observable - replace this with real HTTP call
    return of({ token: 'mock-token', user: { id:'1', username } }).pipe(
      delay(700),
      tap(resp => localStorage.setItem(this._tokenKey, resp.token))
    );
    // return this.http.post('/api/auth/login', { username, password });
  }

  register(username: string, email: string, password: string) {
    // Replace with actual HTTP call in real app
    return of({ ok: true }).pipe(delay(700));
  }

  logout(){ localStorage.removeItem(this._tokenKey); }
  getToken(){ return localStorage.getItem(this._tokenKey); }
}
