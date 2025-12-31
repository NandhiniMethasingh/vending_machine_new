import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly baseUrl = 'http://localhost:8080/api/v1';

  constructor(private http: HttpClient) {}

  registerTempUser(userData: {
    name: string;
    email: string;
    machineSerial: string;
  }): Observable<{
    sessionId: string;
    userType: string;
    machineId: number;
    redirect: string;
  }> {
    console.log('Registering user:', userData);
    return this.http.post<any>(`${this.baseUrl}/temp-user/register`, userData);
  }

  validateSession(sessionId: string): Observable<{
    valid: boolean;
    name: string;
    sessionId: string;
  }> {
    return this.http.get<any>(`${this.baseUrl}/temp-user/validate/${sessionId}`);
  }
}
