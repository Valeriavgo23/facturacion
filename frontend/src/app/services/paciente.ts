import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class Paciente {

  private apiUrl = 'http://localhost:8080/api/pacientes';

  constructor(private http: HttpClient) {}

 buscarPaciente(documento: string): Observable<any> {

  return this.http.get(`${this.apiUrl}/buscar/${documento}`);



}
  crearPaciente(paciente: any): Observable<any>{
    return this.http.post(`${this.apiUrl}`, paciente);
  }
}

