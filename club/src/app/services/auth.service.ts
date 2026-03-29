import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private api = "http://localhost:8080/api/auth";

  constructor(private http: HttpClient) {}

  signup(data: any) {
    return this.http.post(`${this.api}/signup`, data);
  }

  signin(data: any) {
    return this.http.post(`${this.api}/signin`, data);
  }
}

