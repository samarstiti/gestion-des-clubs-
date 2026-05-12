import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-home-responsable',
  templateUrl: './home-responsable.component.html',
  styleUrls: ['./home-responsable.component.css']
})
export class HomeResponsableComponent implements OnInit {

  adhesions: any[] = [];
  clubId: number = 0;
  message = '';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    const id = localStorage.getItem('idClub');

    if (!id) {
      this.message = " Aucun club assigné";
      return;
    }

    this.clubId = Number(id);
    this.load();
  }

  // ================= LOAD =================
  load() {
    this.http.get<any[]>(
      `http://localhost:8080/api/adhesions/club/${this.clubId}`
    ).subscribe({
      next: (res) => {
        this.adhesions = res;
      },
      error: (err) => {
        console.error(err);
        this.message = " Erreur chargement demandes";
      }
    });
  }

  // ================= ACCEPTER =================
  accepter(id: number) {

    this.http.put(
      `http://localhost:8080/api/adhesions/${id}/accepter`,
      {}
    ).subscribe({
      next: () => {
        this.message = " Demande acceptée";
        this.load();
        this.clearMessage();
      },
      error: (err) => {
        console.error(err);
        this.message = " Erreur acceptation";
      }
    });
  }

  // ================= REFUSER =================
  refuser(id: number) {

    this.http.put(
      `http://localhost:8080/api/adhesions/${id}/refuser`,
      {}
    ).subscribe({
      next: () => {
        this.message = " Demande refusée";
        this.load();
        this.clearMessage();
      },
      error: (err) => {
        console.error(err);
        this.message = " Erreur refus";
      }
    });
  }

  // ================= CLEAN MESSAGE =================
  clearMessage() {
    setTimeout(() => {
      this.message = '';
    }, 3000);
  }
}