import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class Reservation {
  private apiUrl = 'http://localhost:8081/api/reservations';

  constructor(private http: HttpClient) {}

  reserver(membreId: number, data: any) {
    return this.http.post<any>(`${this.apiUrl}/membre/${membreId}`, data);
  }

  getByMembre(membreId: number) {
    return this.http.get<any>(`${this.apiUrl}/membre/${membreId}`);
  }

  getBySeance(seanceId: number) {
    return this.http.get<any>(`${this.apiUrl}/seance/${seanceId}`);
  }

  changerStatut(reservationId: number, statut: string) {
    return this.http.put<any>(`${this.apiUrl}/${reservationId}/statut?statut=${statut}`, {});
  }

  annuler(membreId: number, reservationId: number) {
    return this.http.put<any>(`${this.apiUrl}/${reservationId}/annuler/${membreId}`, {});
  }
  
}
