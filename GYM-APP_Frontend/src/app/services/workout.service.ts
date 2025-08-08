import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Workout } from '../models/workout';

@Injectable({
  providedIn: 'root'
})
export class WorkoutService {

  private apiUrl = 'http://localhost:8085/workouts';

  constructor(private http: HttpClient) {}

  private getAuthHeaders() {
    const token = localStorage.getItem('token');
    return {
      headers: new HttpHeaders({
        Authorization: `Bearer ${token}`
      })
    };
  }

  createWorkout(workout: Workout): Observable<Workout> {
    return this.http.post<Workout>(
      `${this.apiUrl}/trainerAdmin/create`,
      workout,
      this.getAuthHeaders()
    );
  }

  getWorkoutByUserId(userId: number): Observable<Workout> {
    return this.http.get<Workout>(
      `${this.apiUrl}/user/${userId}`,
      this.getAuthHeaders()
    );
  }

  updateWorkout(userId: number, workout: Workout): Observable<Workout> {
    return this.http.put<Workout>(
      `${this.apiUrl}/trainerAdmin/${userId}`,
      workout,
      this.getAuthHeaders()
    );
  }

  deleteWorkout(userId: number): Observable<any> {
    return this.http.delete(
      `${this.apiUrl}/trainerAdmin/${userId}`, 
      { 
        headers: this.getAuthHeaders().headers,
        responseType: 'text' as 'json' 
      }
    );
}

}

