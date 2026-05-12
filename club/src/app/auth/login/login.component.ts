import { Component } from '@angular/core';
import { AuthService } from '../../services/auth.service';
import { UserService } from '../../services/user.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {

  email = '';
  mot_de_passe = '';

  constructor(
    private authService: AuthService,
    private userService: UserService,   // ✅ ajouté
    private router: Router
  ) {}

  login() {

    const data = {
      email: this.email,
      mot_de_passe: this.mot_de_passe
    };

    this.authService.signin(data).subscribe({
      next: (res: any) => {

        console.log('LOGIN RESPONSE:', res);

        // ================= STORAGE DE BASE =================
        localStorage.setItem('isLoggedIn', 'true');
        localStorage.setItem('role', res.role);
        localStorage.setItem('userId', res.id);

        if (res.token) {
          localStorage.setItem('token', res.token);
        }

        // ================= ROUTING =================
        if (res.role === 'Admin') {
          this.router.navigate(['/admin/admin-home']);
        }

        else if (res.role === 'Responsable') {
          // ✅ Charger le profil complet pour récupérer idClub
          this.userService.getUserById(res.id).subscribe({
            next: (profil: any) => {

              if (profil.idClub) {
                localStorage.setItem('idClub', profil.idClub);
                console.log('idClub stocké :', profil.idClub);
              } else {
                // Responsable sans club assigné — on nettoie pour éviter
                // qu'une ancienne valeur reste dans le localStorage
                localStorage.removeItem('idClub');
                console.warn('Ce responsable n\'a pas encore de club assigné.');
              }

              this.router.navigate(['/home-responsable']);
            },
            error: (err) => {
              console.error('Erreur récupération profil', err);
              // On redirige quand même, home-responsable affichera le message d'erreur
              this.router.navigate(['/home-responsable']);
            }
          });
        }

        else {
          this.router.navigate(['/home-etudiant']);
        }
      },

      error: (err) => {
        console.log(err);
        alert('Email ou mot de passe incorrect');
      }
    });
  }
}