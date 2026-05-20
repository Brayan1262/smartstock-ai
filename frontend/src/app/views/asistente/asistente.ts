import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

interface Mensaje {
  texto: string;
  origen: 'usuario' | 'asistente';
}

@Component({
  selector: 'app-asistente',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './asistente.html',
  styleUrls: ['./asistente.css']
})
export class AsistenteComponent implements OnInit {
  mensajes: Mensaje[] = [];
  entrada = '';
  cargando = false;

  quicks = [
    '¿Qué se vende mejor?',
    '¿Qué debo reponer?',
    'Resumen del negocio',
    '¿Cuánto vale el inventario?',
    '¿Cómo van las ventas?'
  ];

  constructor(private api: ApiService) {}

  ngOnInit(): void {
    this.mensajes.push({ texto: 'Hola, soy tu asistente SmartStock AI. ¿En qué puedo ayudarte?', origen: 'asistente' });
  }

  enviarPregunta(texto?: string): void {
    const pregunta = texto ?? this.entrada.trim();
    if (!pregunta) return;

    this.mensajes.push({ texto: pregunta, origen: 'usuario' });
    this.entrada = '';
    this.cargando = true;

    this.api.preguntarAsistente(pregunta).subscribe({
      next: (resp) => {
        this.mensajes.push({ texto: resp.respuesta, origen: 'asistente' });
        this.cargando = false;
      },
      error: () => {
        this.mensajes.push({ texto: 'No se pudo conectar con el asistente. Verifica el backend.', origen: 'asistente' });
        this.cargando = false;
      }
    });
  }
}
