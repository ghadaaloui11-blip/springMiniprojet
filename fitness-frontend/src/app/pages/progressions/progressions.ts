import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Auth } from '../../core/services/auth';
import { Progression } from '../../core/services/progression';


@Component({
  selector: 'app-progressions',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './progressions.html',
  styleUrl: './progressions.css',
})
export class Progressions implements OnInit {
  progressions: any[] = [];
  poids: number = 0;
  performance = '';
  successMsg = '';
  user: any;

  constructor(private authService: Auth,
              private progressionService: Progression) {}

  ngOnInit() {
    this.user = this.authService.getUser();
    this.loadProgressions();
  }

  loadProgressions() {
    this.progressionService.getMesProgressions(this.user.id).subscribe({
      next: (res) => this.progressions = res.data || [],
      error: () => this.progressions = []
    });
  }

  enregistrer() {
    this.progressionService.enregistrer(this.user.id, {
      poids: this.poids, performance: this.performance
    }).subscribe({
      next: () => {
        this.successMsg = 'Progression enregistrée!';
        this.poids = 0; this.performance = '';
        setTimeout(() => this.successMsg = '', 2000);
        this.loadProgressions();
      },
      error: (err) => alert(err.error?.message || 'Erreur')
    });
  }
}
