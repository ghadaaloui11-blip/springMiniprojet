import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class Abonnement {
  private apiUrl = 'http://localhost:8081/api/membre/abonnements';

  constructor(private http: HttpClient) {}

  souscrire(membreId: number, data: any) {
    return this.http.post<any>(`${this.apiUrl}/souscrire/${membreId}`, data);
  }

  getMesAbonnements(membreId: number) {
    return this.http.get<any>(`${this.apiUrl}/${membreId}`);
  }

  getActif(membreId: number) {
    return this.http.get<any>(`${this.apiUrl}/${membreId}/actif`);
  }
  
}
