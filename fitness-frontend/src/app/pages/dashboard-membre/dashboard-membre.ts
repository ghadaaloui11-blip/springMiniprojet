import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { Abonnement } from '../../core/services/abonnement';
import { Auth } from '../../core/services/auth';

@Component({
  selector: 'app-dashboard-membre',
  standalone: true, 
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard-membre.html',
  styleUrl: './dashboard-membre.css',
})
export class DashboardMembre implements OnInit {

  user: any;
  abonnementActif: any = null;
  abonnementStatut = 'Aucun';

  constructor(
    private authService: Auth,
    private abonnementService: Abonnement,
    private router: Router
  ) {}

  ngOnInit() {
    this.user = this.authService.getUser();

    if (!this.user || !this.user.id) {
      this.router.navigate(['/login']);
      return;
    }

    this.loadAbonnement();
  }

  loadAbonnement() {
    this.abonnementService.getActif(this.user.id).subscribe({
      next: (res) => {
        console.log('Abonnement actif:', res);

        const data = res?.data || res;

        this.abonnementActif = data;
        this.abonnementStatut = data?.statut || 'Aucun';
      },
      error: (err) => {
        console.log('Erreur abonnement:', err);
        this.abonnementActif = null;
        this.abonnementStatut = 'Aucun';
      }
    });
  }

  souscrire(type: string) {
    this.abonnementService.souscrire(this.user.id, { type }).subscribe({
      next: () => {
        alert('Abonnement créé ✅'); 
        this.loadAbonnement();     
      },
      error: (err) => {
        console.log(err);
        alert(err.error?.message || 'Erreur lors de la souscription');
      }
    });
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}