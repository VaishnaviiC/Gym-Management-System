import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
 
@Injectable({
  providedIn: 'root'
})
export class PaymentService {
 
  constructor(private http: HttpClient) { }
 
  private apiUrl = 'http://localhost:8085/payments';
 
   getHeaders(): { headers: HttpHeaders } {
     return {
       headers: new HttpHeaders({
         Authorization: `Bearer ${localStorage.getItem('token')}`
       })
     };
   }
 
  createPayment(paymentData: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/add`, paymentData, this.getHeaders());
  }
 
  getPaymentStatus(paymentId:String, packageId: number): Observable<any>
  {
    return this.http.get<any>(`${this.apiUrl}/${paymentId}/status/${packageId}`, this.getHeaders());
  }
}