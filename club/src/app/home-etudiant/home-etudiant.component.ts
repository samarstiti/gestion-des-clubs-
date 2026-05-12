import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { finalize } from 'rxjs/operators';

@Component({
  selector: 'app-home-etudiant',
  templateUrl: './home-etudiant.component.html',
  styleUrls: ['./home-etudiant.component.css']
})
export class HomeEtudiantComponent implements OnInit {

  clubs: any[] = [];
  demandes: any[] = [];
  userId!: number;

  message = '';
  loading = false;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.userId = Number(localStorage.getItem('userId'));
    this.loadAll();
  }

  loadAll() {
    this.getClubs();
    this.getDemandes();
  }

  getClubs() {
    this.http.get<any[]>('http://localhost:8080/api/clubs')
      .subscribe(res => this.clubs = res.filter(c => c.actif));
  }

  getDemandes() {
    this.http.get<any[]>(
      `http://localhost:8080/api/adhesions/user/${this.userId}`
    ).subscribe(res => this.demandes = res);
  }

  hasAlreadyApplied(clubId: number): boolean {
    return this.demandes.some(d => d.clubId === clubId);
  }

  demanderJoin(clubId: number) {

    if (this.loading) return;

    this.loading = true;
    this.message = '⏳ Traitement en cours...';

    const body = {
      userId: this.userId,
      clubId: clubId
    };

    this.http.post(
      'http://localhost:8080/api/adhesions',
      body
    ).subscribe({

      next: () => {
        this.message = '✅ Demande envoyée avec succès';
        this.getDemandes();
        this.loading = false;

        setTimeout(() => this.message = '', 3000);
      },

      error: (err) => {
        console.error(err);
        this.message = err.error?.message || "❌ Erreur serveur";
        this.loading = false;
      }
    });
  }
}