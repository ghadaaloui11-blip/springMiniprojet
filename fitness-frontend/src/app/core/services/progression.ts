import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class Progression {
  private apiUrl = 'http://localhost:8081/api/membre/progression';

  constructor(private http: HttpClient) {}

  enregistrer(membreId: number, data: any) {
    return this.http.post<any>(`${this.apiUrl}/${membreId}`, data);
  }

  getMesProgressions(membreId: number) {
    return this.http.get<any>(`${this.apiUrl}/${membreId}`);
  }
  
}
