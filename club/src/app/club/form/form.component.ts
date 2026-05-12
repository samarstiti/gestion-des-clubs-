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
    actif: true,
    description: ''
  };
  selectedFile!: File;
  constructor(private clubService: ClubService) { }

  save() {

    this.clubService.createClub(this.club).subscribe({

      next: () => {
        alert('Club créé !');
      },

      error: (err) => {
        console.error(err);
        alert('Erreur création club');
      }
    });
  }
  onFileSelected(event: any) { this.selectedFile = event.target.files[0]; console.log(this.selectedFile); }
}

