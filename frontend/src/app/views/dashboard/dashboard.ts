import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { ApiService, DashboardInventarioResponse } from '../../services/api.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.html',
  styleUrls: ['./dashboard.css']
})
export class DashboardComponent {
  loading = true;
  error = '';
  dashboard?: DashboardInventarioResponse;

  constructor(private api: ApiService) {
    this.cargarDashboard();
  }

  cargarDashboard(): void {
    this.loading = true;
    this.error = '';

    this.api.obtenerDashboard().subscribe({
      next: data => {
        this.dashboard = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudo cargar el dashboard. Verifica la conexión con el backend.';
        this.loading = false;
      }
    });
  }

  formatearMoneda(value: number): string {
    return new Intl.NumberFormat('es-PE', {
      style: 'currency',
      currency: 'PEN'
    }).format(value);
  }
}
