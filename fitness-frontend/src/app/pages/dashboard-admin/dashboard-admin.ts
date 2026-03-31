import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Admin } from '../../core/services/admin';
import { Auth } from '../../core/services/auth';

@Component({
  selector: 'app-dashboard-admin',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard-admin.html',
  styleUrl: './dashboard-admin.css',
})
export class DashboardAdmin implements OnInit {
  users: any[] = [];

  constructor(private authService: Auth,
              private adminService: Admin) {}

  ngOnInit() { this.loadUsers(); }

  loadUsers() {
    this.adminService.getAllUsers().subscribe({
      next: (res) => this.users = res.data || [],
      error: () => this.users = []
    });
  }

  toggleActif(userId: number) {
    this.adminService.toggleActif(userId).subscribe({
      next: () => this.loadUsers(),
      error: (err) => alert(err.error?.message || 'Erreur')
    });
  }

  logout() { this.authService.logout(); }
}