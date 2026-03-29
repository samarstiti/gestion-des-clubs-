import { Component } from '@angular/core';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  email = "";
  mot_de_passe = "";

  constructor(private authService: AuthService,
    private router: Router
  ) {}

  login() {
    const data = {
      email: this.email,
      mot_de_passe: this.mot_de_passe
    };

    this.authService.signin(data).subscribe({
      next: (res) => {
        console.log("SUCCESS", res);
        alert("Login réussi");
        this.router.navigate(['/home']);
      },
      error: (err) => {
        console.log("ERROR", err);
        alert("Erreur login");
      }
    });
  }
}
