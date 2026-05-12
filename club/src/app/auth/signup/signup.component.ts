import { Component } from '@angular/core';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-signup',
  templateUrl: './signup.component.html',
  styleUrls: ['./signup.component.css']
})
export class SignupComponent {

  user = {
    nomComplet: '',
    email: '',
    telephone: '',
    mot_de_passe: '',
    role: ''
  };

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  register() {

    if (!this.user.role) {
      alert("Veuillez choisir un rôle !");
      return;
    }
    this.authService.signup(this.user).subscribe({

      next: () => {
        alert("Compte créé avec succès !");
        if (this.user.role === 'Admin') {
          this.router.navigate(['/admin']);
        }
        else if (this.user.role === 'Responsable') {
          this.router.navigate(['/home-responsable']);
        }
        else {
          this.router.navigate(['/home-etudiant']);
        }
      },

      error: () => {
        alert("Erreur lors de la création du compte");
      }
    });
  }
}