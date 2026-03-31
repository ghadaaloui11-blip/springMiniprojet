import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class Programme {
  private apiUrl = 'http://localhost:8081/api/programmes';

  constructor(private http: HttpClient) {}

  getAll() {
    return this.http.get<any>(`${this.apiUrl}`);
  }

  getByCoach(coachId: number) {
    return this.http.get<any>(`${this.apiUrl}/coach/${coachId}`);
  }

  create(coachId: number, data: any) {
    return this.http.post<any>(`${this.apiUrl}/coach/${coachId}`, data);
  }

  update(coachId: number, programmeId: number, data: any) {
    return this.http.put<any>(`${this.apiUrl}/${programmeId}/coach/${coachId}`, data);
  }

  delete(coachId: number, programmeId: number) {
    return this.http.delete<any>(`${this.apiUrl}/${programmeId}/coach/${coachId}`);
  }
  
}
