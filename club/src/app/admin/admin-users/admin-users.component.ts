import { Component, OnInit } from '@angular/core';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-admin-users',
  templateUrl: './admin-users.component.html',
  styleUrls: ['./admin-users.component.css']
})
export class AdminUsersComponent implements OnInit {

  users: any[] = [];

  constructor(private authService: AuthService) { }

  ngOnInit(): void {
    this.getAllUsers();
  }

  getAllUsers() {
    // Appel API pour récupérer tous les utilisateurs
    this.authService.getAllUsers().subscribe({
      next: (res: any) => this.users = res,
      error: () => alert("Erreur lors du chargement des utilisateurs")
    });
  }

  deleteUser(userId: string) {
    if (confirm("Voulez-vous vraiment supprimer cet utilisateur ?")) {
      this.authService.deleteUser(userId).subscribe({
        next: () => this.getAllUsers(), // rafraîchir la liste
        error: () => alert("Erreur lors de la suppression")
      });
    }
  }

  toggleRole(user: any) {
    const newRole = user.role === 'admin' ? 'user' : 'admin';
    this.authService.updateUserRole(user.id, newRole).subscribe({
      next: () => this.getAllUsers(),
      error: () => alert("Erreur lors de la mise à jour du rôle")
    });
  }
}