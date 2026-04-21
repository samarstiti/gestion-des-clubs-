import { Component, OnInit } from '@angular/core';
import { ClubService, Club } from '../../services/club.service';

@Component({
  selector: 'app-club-list',
  templateUrl: './list.component.html',
  styleUrls: ['./list.component.css']
})
export class ListComponent implements OnInit {

  clubs: Club[] = [];
  selectedClub: any = null;
selectedFile: File | null = null;

constructor(private clubService: ClubService) {}
  ngOnInit(): void {
    this.loadClubs();
  }

  loadClubs() {
    this.clubService.getClubs().subscribe(data => {
      this.clubs = data;
    });
  }
onFileSelected(event: any) {
  this.selectedFile = event.target.files[0];
}
editClub(club: any) {
  this.selectedClub = { ...club }; // copie du club
}

updateClub() {
  this.clubService.updateClub(this.selectedClub.id, this.selectedClub)
    .subscribe(() => {
      alert('Club modifié avec succès');
      this.selectedClub = null;
      this.loadClubs();
    });}

  archiveClub(id: number) {
    this.clubService.getClub(id).subscribe(club => {
      club.actif = false;
      this.clubService.updateClub(id, club).subscribe(() => {
        this.loadClubs();
      });
    });
  }
  toggleArchive(club: Club) {
  const updatedClub = {
    ...club,
    actif: !club.actif
  };

  this.clubService.updateClub(club.id!, updatedClub).subscribe(() => {
    club.actif = !club.actif; // mise à jour UI immédiate
  });
}
}