import { Component, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Programme } from '../../core/services/programme';
import { Auth } from '../../core/services/auth';

@Component({
  selector: 'app-programmes',
  standalone: true,
  imports: [],
  templateUrl: './programmes.html',
  styleUrl: './programmes.css'
})
export class Programmes implements OnInit {
  programmes: any[] = [];
  user: any;

  constructor(private programmeService: Programme,
              private authService: Auth) {}

  ngOnInit() {
    this.user = this.authService.getUser();
    this.loadProgrammes();
  }

  loadProgrammes() {
    this.programmeService.getAll().subscribe({
      next: (res) => {
        this.programmes = res.data || [];
        console.log('Loaded:', this.programmes.length, 'programmes');
      },
      error: () => this.programmes = []
    });
  }
}