import { Component, OnInit } from '@angular/core';
import { ClubService, Club } from '../../services/club.service';

@Component({
  selector: 'app-admin-home',
  templateUrl: './admin-home.component.html',
  styleUrls: ['./admin-home.component.css']
})
export class AdminHomeComponent implements OnInit {

  clubs: Club[] = [];

  constructor(private clubService: ClubService) {}

  ngOnInit(): void {
    this.loadClubs();
  }

  loadClubs(): void {
    this.clubService.getClubs().subscribe((data) => {
      this.clubs = data || [];
    });
  }

  archiveClub(club: Club): void {
    const updated = {
      ...club,
      actif: !club.actif
    };

    this.clubService.updateClub(club.id!, updated).subscribe(() => {
      club.actif = !club.actif;
    });
  }

  // ===== STATS (IMPORTANT : PAS dans HTML) =====
  get totalClubs(): number {
    return this.clubs?.length || 0;
  }

  get activeClubs(): number {
    return this.clubs ? this.clubs.filter(c => c.actif).length : 0;
  }

  get archivedClubs(): number {
    return this.clubs ? this.clubs.filter(c => !c.actif).length : 0;
  }
}