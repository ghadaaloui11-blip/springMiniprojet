import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class Admin {
  private apiUrl = 'http://localhost:8081/api/admin';

  constructor(private http: HttpClient) {}

  getAllUsers() {
    return this.http.get<any>(`${this.apiUrl}/utilisateurs`);
  }

  toggleActif(userId: number) {
    return this.http.put<any>(`${this.apiUrl}/utilisateurs/${userId}/toggle`, {});
  }
  
}
