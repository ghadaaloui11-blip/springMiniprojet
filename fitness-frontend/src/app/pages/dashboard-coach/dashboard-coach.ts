import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Auth } from '../../core/services/auth';
import { Programme } from '../../core/services/programme';

@Component({
  selector: 'app-dashboard-coach',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './dashboard-coach.html',
  styleUrl: './dashboard-coach.css',
})
export class DashboardCoach implements OnInit {
  user: any;
  programmes: any[] = [];
  newTitre = '';
  newNiveau = 'DEBUTANT';

  constructor(private authService: Auth,
              private programmeService: Programme) {}

  ngOnInit() {
    this.user = this.authService.getUser();
    this.loadProgrammes();
  }

  loadProgrammes() {
    this.programmeService.getByCoach(this.user.id).subscribe({
      next: (res) => {
        console.log('Programmes response:', res);
        this.programmes = res.data || res || [];
      },
      error: (err) => {
        console.log('Load error:', err);
        this.programmes = [];
      }
    });
  }

  creerProgramme() {
    if (!this.newTitre) return;
    this.programmeService.create(this.user.id, {
      titre: this.newTitre, niveau: this.newNiveau
    }).subscribe({
      next: (res) => {
        console.log('Created:', res);
        this.newTitre = '';
        this.loadProgrammes();
      },
      error: (err) => {
        console.log('Create error:', err);
        this.programmes = [];
      }
    });
  }

  supprimerProgramme(programmeId: number) {
    this.programmeService.delete(this.user.id, programmeId).subscribe({
      next: () => this.loadProgrammes(),
      error: (err) => alert(err.error?.message || 'Erreur')
    });
  }

  logout() { this.authService.logout(); }
}
