import { authGuard } from './core/guards/auth-guard';
import { Routes } from '@angular/router';
import { Progressions } from './pages/progressions/progressions';
import { Reservations } from './pages/reservations/reservations';
import { Programmes } from './pages/programmes/programmes';
import { DashboardAdmin } from './pages/dashboard-admin/dashboard-admin';
import { Login } from './pages/login/login';
import { Register } from './pages/register/register';
import { DashboardMembre } from './pages/dashboard-membre/dashboard-membre';
import { DashboardCoach } from './pages/dashboard-coach/dashboard-coach';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: Login },
  { path: 'register', component: Register },
  { path: 'dashboard-membre', component: DashboardMembre, canActivate: [authGuard] },
  { path: 'dashboard-coach', component: DashboardCoach, canActivate: [authGuard] },
  { path: 'dashboard-admin', component: DashboardAdmin, canActivate: [authGuard] },
  { path: 'programmes', component: Programmes, canActivate: [authGuard] },
  { path: 'reservations', component: Reservations, canActivate: [authGuard] },
  { path: 'progression', component: Progressions, canActivate: [authGuard] },
  { path: '**', redirectTo: 'login' }
];