import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class AccountcontrollerService {
  constructor(private http: HttpClient) {}
  getAllAccountsForUser_get(param: any): Observable<any> {
    let params = new HttpParams();
    if(param!==undefined) params = params.set('param', String(param));
    const options:any = { params };
    return this.http.get<any>(`/api/accounts`, options);
  }
}