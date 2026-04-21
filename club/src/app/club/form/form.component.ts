import { Component } from '@angular/core';
import { ClubService, Club } from '../../services/club.service';

@Component({
  selector: 'app-club-form',
  templateUrl: './form.component.html',
  styleUrls: ['./form.component.css']
})
export class FormComponent {

  club: Club = {
    nom: '',
    mail: '',
    logo: '',
    actif: true
  };

  constructor(private clubService: ClubService) {}

  save() {
    this.clubService.createClub(this.club).subscribe(() => {
      alert('Club créé !');
    });
  }
  
}