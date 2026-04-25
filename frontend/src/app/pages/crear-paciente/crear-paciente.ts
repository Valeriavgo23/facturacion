
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { Paciente } from '../../services/paciente';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-crear-paciente',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './crear-paciente.html',
  styleUrls: ['./crear-paciente.css']
})
export class CrearPacienteComponent implements OnInit {

  paciente = {
    cedula: '',
    nombre: '',
    apellido:  '',
    fechaNacimiento:  '',
    telefono:  '',
    direccion:  ''
  };

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private pacienteService: Paciente
  ) {}

  ngOnInit(): void {
    // Escuchar los parámetros de la URL para prellenar la cédula
    this.route.queryParams.subscribe(params => {
      if (params['cedula']) {
        this.paciente.cedula = params['cedula'];
      }
    });
  }

  guardarPaciente() {
    // Convertimos la cédula a número para que coincida con el tipo Long del backend
    const pacienteData = {
      ...this.paciente,
      cedula: Number(this.paciente.cedula)
    };

    this.pacienteService.crearPaciente(pacienteData).subscribe({
      next: () => {
        alert('Paciente creado con éxito');
        this.router.navigate(['/busqueda']);
      },
      error: (err) => {
        console.error('Error completo del servidor:', err);
        const mensajeError = err.error?.mensaje || 'Error de conexión con el servidor (¿Está encendido?)';
        alert('No se pudo crear el paciente: ' + mensajeError);
      }
    });
  }
}
