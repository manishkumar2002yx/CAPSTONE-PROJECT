import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class TransactioncontrollerService {
  constructor(private http: HttpClient) {}
  initiateTransaction_post(body: any): Observable<any> {
    const options:any = {};
    return this.http.post<any>(`/api/transfers`, body ?? {}, options);
  }
  getTransactionsForAccount_get(accountId: any): Observable<any> {
    let params = new HttpParams();
    if(accountId!==undefined) params = params.set('accountId', String(accountId));
    const options:any = { params };
    return this.http.get<any>(`/api/transfers`, options);
  }
}