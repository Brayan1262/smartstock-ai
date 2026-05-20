import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { ApiService, RecomendacionStockResponse } from '../../services/api.service';

@Component({
  selector: 'app-recomendaciones',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './recomendaciones.html',
  styleUrls: ['./recomendaciones.css']
})
export class RecomendacionesComponent {
  loading = true;
  error = '';
  recomendaciones: RecomendacionStockResponse[] = [];

  constructor(private api: ApiService) {
    this.cargarRecomendaciones();
  }

  cargarRecomendaciones(): void {
    this.loading = true;
    this.error = '';

    this.api.obtenerRecomendacionesStock().subscribe({
      next: data => {
        this.recomendaciones = [...data].sort((a, b) => this.prioridad(b.nivelRiesgo) - this.prioridad(a.nivelRiesgo));
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar las recomendaciones. Verifica el backend.';
        this.loading = false;
      }
    });
  }

  prioridad(nivel: string): number {
    return nivel === 'CRITICO' ? 4 : nivel === 'ALTO' ? 3 : nivel === 'MEDIO' ? 2 : 1;
  }

  obtenerClaseRiesgo(nivel: string): string {
    return nivel === 'CRITICO'
      ? 'bg-danger'
      : nivel === 'ALTO'
      ? 'bg-warning text-dark'
      : nivel === 'MEDIO'
      ? 'bg-info text-dark'
      : 'bg-success';
  }
}
