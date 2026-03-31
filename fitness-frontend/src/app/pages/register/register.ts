import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Auth } from '../../core/services/auth';

@Component({
  selector: 'app-register',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register {
  nom = ''; prenom = ''; email = '';
  motDePasse = ''; role = 'MEMBRE'; specialite = '';
  errorMsg = ''; successMsg = '';

  constructor(private authService: Auth, private router: Router) {}
  onRegister() {
    const data: any = {
      nom: this.nom,
      prenom: this.prenom,
      email: this.email,
      motDePasse: this.motDePasse,
      role: this.role
    };
    if (this.role === 'COACH' && this.specialite) {
      data.specialite = this.specialite;
    }
    this.authService.register(data).subscribe({
      next: () => {
        this.successMsg = 'Inscription réussie! Redirection...';
        setTimeout(() => {
          if (this.role === 'MEMBRE') this.router.navigate(['/dashboard-membre']);
          else this.router.navigate(['/dashboard-coach']);
        }, 1500);
      },
      error: (err) => this.errorMsg = err.error?.message || 'Erreur lors de l\'inscription.'
    });
  }
}
