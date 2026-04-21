import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  title = 'club';
 get isAdmin(): boolean {
  return localStorage.getItem('role') === 'ADMIN';
}
}

