import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Venta } from '../../services/api.service';

@Component({
  selector: 'app-historial-ventas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './historial-ventas.html',
  styleUrls: ['./historial-ventas.css']
})
export class HistorialVentasComponent implements OnInit {
  ventas: Venta[] = [];
  ventasFiltradas: Venta[] = [];
  buscarTexto = '';
  cargando = false;
  mensajeError = '';

  constructor(private apiService: ApiService) {}

  ngOnInit(): void {
    this.cargarVentas();
  }

  cargarVentas(): void {
    this.cargando = true;
    this.mensajeError = '';

    this.apiService.obtenerVentas().subscribe({
      next: (data) => {
        this.ventas = [...data].sort((a, b) => {
          const fechaA = new Date(a.fechaVenta).getTime();
          const fechaB = new Date(b.fechaVenta).getTime();
          return fechaB - fechaA;
        });
        this.actualizarFiltro();
        this.cargando = false;
      },
      error: () => {
        this.mensajeError = 'No se pudieron cargar las ventas. Verifica que el backend esté disponible.';
        this.cargando = false;
      }
    });
  }

  actualizarFiltro(): void {
    const texto = this.buscarTexto.trim().toLowerCase();
    if (!texto) {
      this.ventasFiltradas = [...this.ventas];
      return;
    }

    this.ventasFiltradas = this.ventas.filter((venta) => {
      const observacion = venta.observacion ? venta.observacion.toLowerCase() : '';
      const estado = venta.estado ? venta.estado.toLowerCase() : '';
      return observacion.includes(texto) || estado.includes(texto);
    });
  }

  get totalRegistros(): number {
    return this.ventasFiltradas.length;
  }

  get totalVendido(): number {
    return this.ventasFiltradas.reduce((total, venta) => total + (venta.total || 0), 0);
  }

  estadoBadge(estado: string): string {
    if (!estado) {
      return 'bg-secondary';
    }
    return estado.toUpperCase() === 'CANCELADA' ? 'bg-danger' : 'bg-success';
  }
}
