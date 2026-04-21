import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-admin-navbar',
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent {

  constructor(private router: Router) {}


  isClubMenuOpen = false;

  logout(): void {
    localStorage.removeItem('token');
    localStorage.removeItem('role');
  }

  toggleClubsMenu(): void {
    this.isClubMenuOpen = !this.isClubMenuOpen;
  }

  closeMenu(): void {
    this.isClubMenuOpen = false;
  }

  get isAdmin(): boolean {
    return localStorage.getItem('role') === 'ADMIN';
  }

  goTo(path: string): void {
    this.router.navigate([path]);
  }
}