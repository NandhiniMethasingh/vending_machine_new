import { Injectable } from '@angular/core';
import { delay, Observable, of, throwError } from 'rxjs';
import { LoginModel } from '../models/login.model';
import { RegisterModel } from '../models/register.model';

@Injectable({ providedIn: 'root' })
export class AuthService {
  login(payload: LoginModel): Observable<boolean> {
    // mock login – always success after a short delay
    if (!payload.username || !payload.password) {
      return throwError(() => new Error('Invalid credentials'));
    }
    return of(true).pipe(delay(800));
  }

  register(payload: RegisterModel): Observable<boolean> {
    // mock signup
    if (!payload.email.includes('@')) {
      return throwError(() => new Error('Invalid email'));
    }
    return of(true).pipe(delay(900));
  }
}
