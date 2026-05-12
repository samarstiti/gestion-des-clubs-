/*import { Injectable } from '@angular/core';
import { CanActivate, Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class AdminGuard implements CanActivate {

  constructor(private router: Router) {}

  canActivate(): boolean {

    const role = localStorage.getItem('role');

    if (role === 'ROLE_ADMIN') {
      return true;
    }

    alert("Accès refusé : Admin uniquement");
    this.router.navigate(['/home']);
    return false;
  }
}*/