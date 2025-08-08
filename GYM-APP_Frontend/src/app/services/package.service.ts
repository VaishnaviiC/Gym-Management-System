import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
@Injectable({
 providedIn: 'root'
})
export class PackageService {
 private baseUrl = 'http://localhost:8085/packages';
 constructor(private http: HttpClient) {}
 getHeaders(): { headers: HttpHeaders } {
   return {
     headers: new HttpHeaders({
       Authorization: `Bearer ${localStorage.getItem('token')}`
     })
   };
 }
 
 getAllPackages(): Observable<any[]> {
   return this.http.get<any[]>(`${this.baseUrl}/member-admin/all`, this.getHeaders());
 }
 createPackage(packageData: any): Observable<any> {
   return this.http.post<any>(`${this.baseUrl}/admin/create`, packageData, this.getHeaders());
 }
 updatePackage(id: number, packageData: any): Observable<any> {
   return this.http.put<any>(`${this.baseUrl}/admin/update/${id}`, packageData, this.getHeaders());
 }

deletePackage(id: number): Observable<any> {
  return this.http.delete(`${this.baseUrl}/admin/delete/${id}`, 
    {
    headers: this.getHeaders().headers,
    responseType: 'text' as 'json' 
  });
}
}