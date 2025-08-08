import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { LoginModel } from '../models/login.model';

@Injectable({
    providedIn: 'root',
})
export class AuthService {
    private apiUrl = 'http://localhost:8085/user/login'; // Ensure this is your correct API URL

    constructor(private http: HttpClient) {}

    login(email: string, password: string): Observable<any> {
        const loginData: LoginModel = { email, password};
        return this.http.post<any>(`${this.apiUrl}`, loginData);
    }

    logout(): void {
        // Remove token and any user data from storage
        if (typeof window !== 'undefined') {
            localStorage.removeItem('token');
        }
    }

    isAuthenticated(): boolean {
        // Check if the user is authenticated by checking the presence of the token
        if (typeof window !== 'undefined') {
            return !!localStorage.getItem('token');
        }
        return false; // Not authenticated if localStorage is not accessible
    }

    storeToken(token: string): void {
        // Store the token in local storage
        if (typeof window !== 'undefined') {
            localStorage.setItem('token', token);
        }
    }
}
