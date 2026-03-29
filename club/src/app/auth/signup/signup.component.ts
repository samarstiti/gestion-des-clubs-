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
    role: 'ETUDIANT'
  };

  constructor(private authService: AuthService,
    private router: Router
  ) { }

  register() {
    this.authService.signup(this.user).subscribe({
      next: () => {
        alert("Compte créé !");
        this.router.navigate(['/home']); 
      },
      error: () => {
        alert("Erreur signup");
      }
    });
  }
}
