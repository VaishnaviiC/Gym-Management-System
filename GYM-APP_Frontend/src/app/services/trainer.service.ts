import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { User } from '../models/user';


@Injectable({
  providedIn: 'root'
})
export class TrainerService {
  private baseUrl = 'http://localhost:8085'; 

  constructor(private http: HttpClient) {}

  private getAuthHeaders() {
    const token = localStorage.getItem('token');
    return {
      headers: {
        Authorization: `Bearer ${token}`
      }
    };
  }

  // Add Trainer by User ID
  addTrainerByUserId(userId: number, trainerData: any): Observable<any> {
    return this.http.post<any>(
      `${this.baseUrl}/trainer/admin/add/${userId}`,
      trainerData,
      this.getAuthHeaders()
    );
  }

  // Delete Trainer by ID
  deleteTrainer(id: number): Observable<string> {
    return this.http.delete<any>(
      `${this.baseUrl}/trainer/admin/delete/${id}`,
      {
        headers: this.getAuthHeaders().headers,
        responseType: 'text' as 'json' // Ensure the response is treated as text
      }
    );
  }

  // Get Trainer by ID
  getTrainerById(id: number): Observable<any> {
    return this.http.get<any>(
      `${this.baseUrl}/trainer/admin/${id}`,
      this.getAuthHeaders()
    );
  }

  // Get All Trainers (for member/admin)
selectTrainer(trainerId: number, memberId: number): Observable<any> {
  return this.http.post<any>(
    `${this.baseUrl}/trainer-mapping/assign?trainerId=${trainerId}&memberId=${memberId}`,
    {},
    this.getAuthHeaders()
  );
}

getMembersUnderTrainer(trainerId: number): Observable<any[]> {
  return this.http.get<any[]>(
    `${this.baseUrl}/trainer-mapping/${trainerId}/member-details`,
    this.getAuthHeaders()
  );
}





getTrainerOfMember(memberId: number): Observable<any[]> {
  return this.http.get<any[]>(
    `${this.baseUrl}/trainer-mapping/member/${memberId}/trainer-details`,
    this.getAuthHeaders()
  );
}

updateTrainer(id: number, trainerData: any): Observable<any> {
  return this.http.put<any>(
    `${this.baseUrl}/trainer/admin/update/${id}`,
    trainerData,
    this.getAuthHeaders()
  );
}


getTrainers(): Observable<any[]> {
  return this.http.get<any[]>(
    `${this.baseUrl}/admin/trainer/all`,
    this.getAuthHeaders()
  );
}
getuserId(userId: number): Observable<any> {
  return this.http.get<any>(
    `${this.baseUrl}/admin/user/${userId}`,
    this.getAuthHeaders()
  );
}

// trainer.service.ts
getAllUsers(page: number = 0, size: number = 5, roles: string[] = ['MEMBER', 'TRAINER']): Observable<any> {
  const rolesParam = roles.map(role => `roles=${role}`).join('&');
  const url = `${this.baseUrl}/admin/users/all?page=${page}&size=${size}&sortBy=userId&ascending=true&${rolesParam}`;
  return this.http.get<any>(url, this.getAuthHeaders());
}

deleteUser(id: number): Observable<User> {
  return this.http.delete<User>(
    `${this.baseUrl}/admin/deleteuser/${id}`,
    this.getAuthHeaders()
  );
}


  getAllTrainers(): Observable<any[]> {
    return this.http.get<any[]>(
      `${this.baseUrl}/trainer/member-admin/all`,
      this.getAuthHeaders()
    );
  }

  // Get user by ID (for admin)
  getUserById(id: number): Observable<any> {
    return this.http.get<any>(
      `${this.baseUrl}/admin/user/${id}`,
      this.getAuthHeaders()
    );
  }

  // Update user by ID (for admin)
  updateUserById(id: number, userData: any): Observable<any> {
    return this.http.put<any>(
      `${this.baseUrl}/admin/update/${id}`,
      userData,
      this.getAuthHeaders()
    );
  }
}