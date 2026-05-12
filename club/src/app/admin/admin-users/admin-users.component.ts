import { Component, OnInit } from '@angular/core';
import { UserService } from '../../services/user.service';
import { ClubService } from '../../services/club.service';

@Component({
  selector: 'app-admin-users',
  templateUrl: './admin-users.component.html',
  styleUrls: ['./admin-users.component.css']
})
export class AdminUsersComponent implements OnInit {

  users: any[] = [];
  filteredUsers: any[] = [];
  clubs: any[] = [];

  constructor(
    private userService: UserService,
    private clubService: ClubService
  ) {}

  ngOnInit(): void {
    this.loadUsers();
    this.loadClubs();
  }

  // ================= CHARGEMENT =================

  loadUsers() {
    this.userService.getAllUsers().subscribe({
      next: (res) => {
        this.users = res;
        this.applyView(res);
      },
      error: () => alert('Erreur chargement utilisateurs')
    });
  }

  loadClubs() {
    this.clubService.getClubs().subscribe({
      next: (res) => this.clubs = res,
      error: () => alert('Erreur chargement clubs')
    });
  }

  // ================= MAPPING INTERNE =================
  // ✅ [ngValue] sur le select utilise un number — pas besoin de conversion
  private applyView(list: any[]) {
    this.filteredUsers = list.map((u: any) => ({
      ...u,
      selectedClubId: u.idClub ?? null   // number | null
    }));
  }

  // ================= FILTRES =================

  showAll() {
    this.applyView(this.users);
  }

  filterUsers(role: string) {
    this.applyView(this.users.filter(u => u.role === role));
  }

  // ✅ Membres = étudiants qui ont un club assigné (idClub non null)
  filterMembers() {
    this.applyView(
      this.users.filter(u => u.role === 'Etudiant' && u.idClub != null)
    );
  }

  // ================= ASSIGNER UN CLUB =================

  assignClub(user: any) {
    if (!user.selectedClubId) {
      alert('Veuillez choisir un club');
      return;
    }

    // ✅ Convertir en number au cas où le select retourne une string
    const clubId = Number(user.selectedClubId);

    this.userService.assignClub(user.id, clubId).subscribe({
      next: () => {
        alert(`Club affecté avec succès à ${user.nomComplet}`);
        this.loadUsers();
      },
      error: (err) => {
        console.error(err);
        alert("Erreur lors de l'affectation du club");
      }
    });
  }

  // ================= SUPPRIMER =================

  deleteUser(id: number) {
    if (confirm('Supprimer cet utilisateur ?')) {
      this.userService.deleteUser(id).subscribe({
        next: () => this.loadUsers(),
        error: () => alert('Erreur suppression')
      });
    }
  }
}