import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private api = "http://localhost:8080/api/auth";

  constructor(private http: HttpClient) { }

  signup(data: any): Observable<any> {
    return this.http.post(`${this.api}/signup`, data);
  }

  signin(data: any): Observable<any> {
    return this.http.post(`${this.api}/signin`, data);
  }

  loginSession() {
    localStorage.setItem('isLoggedIn', 'true');
  }

  logout() {
    localStorage.removeItem('isLoggedIn');
  }

  isLoggedIn(): boolean {
    return localStorage.getItem('isLoggedIn') === 'true';
  }
  getAllUsers() {
    return this.http.get(`${this.api}/users`);
  }

  deleteUser(userId: string) {
    return this.http.delete(`${this.api}/users/${userId}`);
  }

  updateUserRole(userId: string, role: string) {
    return this.http.patch(`${this.api}/users/${userId}`, { role });
  }
}