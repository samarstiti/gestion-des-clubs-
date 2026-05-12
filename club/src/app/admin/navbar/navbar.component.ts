import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-admin-navbar',
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent {

  isClubMenuOpen = false;

  constructor(private router: Router) {}

  toggleClubsMenu(): void {
    this.isClubMenuOpen = !this.isClubMenuOpen;
  }

  closeMenu(): void {
    this.isClubMenuOpen = false;
  }

  logout(): void {
    // 🔥 1. clear storage
    localStorage.clear();

    // 🔥 2. close menu
    this.isClubMenuOpen = false;

    // 🔥 3. redirect login
    this.router.navigate(['/login']);
  }

  get isAdmin(): boolean {
    return localStorage.getItem('role') === 'Admin';
  }
}