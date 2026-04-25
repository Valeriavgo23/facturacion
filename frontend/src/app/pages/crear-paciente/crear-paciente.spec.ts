import { ComponentFixture, TestBed } from '@angular/core/testing';

import {CrearPacienteComponent} from './crear-paciente';


describe('CrearPaciente', () => {
  let component: CrearPacienteComponent;
  let fixture: ComponentFixture<CrearPacienteComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CrearPacienteComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(CrearPacienteComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
