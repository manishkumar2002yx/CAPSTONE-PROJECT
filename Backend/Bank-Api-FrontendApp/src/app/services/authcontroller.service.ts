import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class AuthcontrollerService {
  constructor(private http: HttpClient) {}
  login_post(body: any): Observable<any> {
    const options:any = {};
    return this.http.post<any>(`/api/auth/login`, body ?? {}, options);
  }
  login_post(body: any): Observable<any> {
    const options:any = {};
    return this.http.post<any>(`/api/auth/login`, body ?? {}, options);
  }
}