import { Component } from '@angular/core';
import { Paciente } from '../../services/paciente';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-busqueda',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './busqueda.html',
})
export class Busqueda {

  documento: string = '';
  pacienteEncontrado: any = null;
  busquedaRealizada: boolean = false;

  constructor(private pacienteService: Paciente) {}

  buscar() {
  // Reiniciamos el estado antes de buscar
  this.busquedaRealizada = false;

  this.pacienteService.buscarPaciente(this.documento).subscribe({
    next: (data: any) => {
      this.pacienteEncontrado = data;
      this.busquedaRealizada = true;
    },
    error: (error) => {
      this.pacienteEncontrado = null;
      this.busquedaRealizada = true;
    }
  });
}
}