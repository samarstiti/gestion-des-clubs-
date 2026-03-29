import { Injectable } from '@angular/core';
import { CanActivate, Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class AdminGuard implements CanActivate {

  constructor(private router: Router) {}

  canActivate(): boolean {
    // Vérifie si l'utilisateur est admin
    const role = localStorage.getItem('role');

    if (role === 'admin') {
      return true; // accès autorisé
    }

    alert("Accès refusé : vous n'êtes pas administrateur");
    this.router.navigate(['/home']); // redirige vers home
    return false;
  }
}