import { Component } from '@angular/core';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  email = '';
  mot_de_passe = '';

  constructor(private authService: AuthService, private router: Router) {}

  login() {
  const data = { email: this.email, mot_de_passe: this.mot_de_passe };

  this.authService.signin(data).subscribe({
    next: (res: any) => {
      let role = 'user';
      if (this.email.endsWith('@admin')) {
        role = 'admin';
      }


      localStorage.setItem('isLoggedIn', 'true');
      localStorage.setItem('role', role);

      alert("Login réussi");

  
      if (role === 'admin') {
        this.router.navigate(['/admin/users']);
      } else {
        this.router.navigate(['/home']);
      }
    },
    error: () => alert("Erreur login")
  });
  }
}
