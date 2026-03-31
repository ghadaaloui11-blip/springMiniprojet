import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Auth } from '../../core/services/auth';

@Component({
  selector: 'app-login',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  email = '';
  motDePasse = '';
  errorMsg = '';

  constructor(private authService: Auth, private router: Router) {}

  onLogin() {
    this.authService.login({ email: this.email, motDePasse: this.motDePasse }).subscribe({
      next: (res) => {
        const role = res.data.role;
        if (role === 'MEMBRE') this.router.navigate(['/dashboard-membre']);
        else if (role === 'COACH') this.router.navigate(['/dashboard-coach']);
        else if (role === 'ADMIN') this.router.navigate(['/dashboard-admin']);
      },
      error: () => this.errorMsg = 'Email ou mot de passe incorrect.'
    });
  }

}
