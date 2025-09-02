import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs/operators';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private tokenKey = 'jwt_token';
  private loginUrl = '/api/auth/login';
  private registerUrl = '/api/users/register';

  constructor(private http: HttpClient) { }

  login(payload: any): Observable<any> {
    return this.http.post<any>(this.loginUrl, payload).pipe(
      tap(res => {
        const token = res?.token || res?.accessToken || res;
        if (token) localStorage.setItem(this.tokenKey, token);
      })
    );
  }

  register(payload: any): Observable<any> {
    return this.http.post<any>(this.registerUrl, payload);
  }

  logout() { localStorage.removeItem(this.tokenKey); }

  get token(): string | null { return localStorage.getItem(this.tokenKey); }
}
