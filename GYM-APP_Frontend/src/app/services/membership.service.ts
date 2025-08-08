import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Membership } from '../models/membership';

@Injectable({
  providedIn: 'root'
})
export class MembershipService {
  private baseUrl = 'http://localhost:8085/memberships';

  constructor(private http: HttpClient) {}

  private getAuthHeaders() {
    const token = localStorage.getItem('token');
    return {
      headers: new HttpHeaders({
        Authorization: `Bearer ${token}`
      })
    };
  }

  getMembershipsByUserId(userId: number): Observable<Membership[]> {
    return this.http.get<Membership[]>(`${this.baseUrl}/member-admin/user/${userId}`,this.getAuthHeaders()
    );
  }
}
