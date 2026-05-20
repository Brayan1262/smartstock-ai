import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-perfil',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './perfil.html',
  styleUrls: ['./perfil.css']
})
export class PerfilComponent {
  nombre = 'Brayan Jair Chavez Oscor';
  iniciales = 'BC';
  rol = 'Administrador / Desarrollador';
  proyecto = 'SmartStock AI';
  tecnologias = ['Angular', 'Java Spring Boot', 'MySQL', 'Bootstrap', 'IA lógica', 'GitHub'];
  github = 'https://github.com/Brayan1262';
  portfolio = 'https://brayan1262.github.io/portafolio-brayan/';
  linkedin = 'https://www.linkedin.com/in/brayan-chavez-218088334/';
  email = 'brayanjairchavez981@gmail.com';
}
