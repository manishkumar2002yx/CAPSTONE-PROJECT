import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class UsercontrollerService {
  constructor(private http: HttpClient) {}
  register_post(body: any): Observable<any> {
    const options:any = {};
    return this.http.post<any>(`/api/users/register`, body ?? {}, options);
  }
  login_post(body: any): Observable<any> {
    const options:any = {};
    return this.http.post<any>(`/api/users/login`, body ?? {}, options);
  }
}