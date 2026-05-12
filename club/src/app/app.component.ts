import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {

  get isAdmin(): boolean {
    return localStorage.getItem('role') === 'Admin';
  }

  get isUser(): boolean {
    return localStorage.getItem('role') === 'Etudiant'
        || localStorage.getItem('role') === 'Responsable';
  }
}
