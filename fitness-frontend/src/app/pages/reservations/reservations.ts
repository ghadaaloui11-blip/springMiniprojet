import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Auth } from '../../core/services/auth';
import { Reservation } from '../../core/services/reservation';

@Component({
  selector: 'app-reservations',
  imports: [CommonModule, RouterLink],
  templateUrl: './reservations.html',
  styleUrl: './reservations.css',
})
export class Reservations implements OnInit {
  reservations: any[] = [];
  user: any;

  constructor(private authService: Auth,
              private reservationService: Reservation) {}

  ngOnInit() {
    this.user = this.authService.getUser();
    this.reservationService.getByMembre(this.user.id).subscribe({
      next: (res) => this.reservations = res.data || [],
      error: () => this.reservations = []
    });
  }

  annuler(reservationId: number) {
    this.reservationService.annuler(this.user.id, reservationId).subscribe({
      next: () => this.ngOnInit(),
      error: (err) => alert(err.error?.message || 'Erreur')
    });
  }
}
