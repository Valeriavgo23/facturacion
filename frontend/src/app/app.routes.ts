import { Routes } from '@angular/router';
import { Busqueda } from './pages/busqueda/busqueda';
import { CrearPacienteComponent } from './pages/crear-paciente/crear-paciente';


export const routes: Routes = [
  { path: '', redirectTo: 'busqueda', pathMatch: 'full' },
  { path: 'busqueda', component: Busqueda },
  { path: 'crear-paciente', component: CrearPacienteComponent },
  { path: '**', redirectTo: 'busqueda' }
];
