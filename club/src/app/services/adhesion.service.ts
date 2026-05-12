
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AdhesionService {

  private api = "http://localhost:8080/api/adhesions";

  constructor(private http: HttpClient) {}

  // ================= HEADERS =================
  private getHeaders() {

    const token = localStorage.getItem('token');

    return {
      headers: {
        Authorization: `Bearer ${token}`
      }
    };
  }

  // ================= GET ALL =================
  getAllAdhesions(): Observable<any> {

    return this.http.get(
      this.api,
      this.getHeaders()
    );
  }

  // ================= GET BY ID =================
  getAdhesionById(id: number): Observable<any> {

    return this.http.get(
      `${this.api}/${id}`,
      this.getHeaders()
    );
  }

  // ================= CREATE =================
  createAdhesion(data: any): Observable<any> {

    return this.http.post(
      this.api,
      data,
      this.getHeaders()
    );
  }

  // ================= UPDATE =================
  updateAdhesion(id: number, data: any): Observable<any> {

    return this.http.put(
      `${this.api}/${id}`,
      data,
      this.getHeaders()
    );
  }

  // ================= ACCEPTER =================
  accepter(id: number): Observable<any> {

    return this.http.put(
      `${this.api}/${id}/accepter`,
      {},
      this.getHeaders()
    );
  }

  // ================= REFUSER =================
  refuser(id: number): Observable<any> {

    return this.http.put(
      `${this.api}/${id}/refuser`,
      {},
      this.getHeaders()
    );
  }

  // ================= DELETE =================
  deleteAdhesion(id: number): Observable<any> {

    return this.http.delete(
      `${this.api}/${id}`,
      this.getHeaders()
    );
  }
}

