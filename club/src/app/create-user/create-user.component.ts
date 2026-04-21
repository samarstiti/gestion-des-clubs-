import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { User } from '../user';
import { UserService } from '../services/user.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-create-user',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './create-user.component.html',
  styleUrls: ['./create-user.component.css']
})
export class CreateUserComponent {
 user: User = {
    nomComplet: '',
    email: '',
    telephone: '',
    mot_de_passe: '',
    role: ''
  };

  constructor(
    private userService: UserService,
    private router: Router
  ) {}

  saveUser() {
    this.userService.createUser(this.user).subscribe({
      next: () => {
        console.log('User created successfully');
        this.router.navigate(['/users']);
      },
      error: (error) => {
        console.error(error);
      }
    });
  }
}
