import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface DashboardInventarioResponse {
  totalProductos: number;
  productosNormales: number;
  productosMedio: number;
  productosAlto: number;
  productosCriticos: number;
  cantidadTotalRecomendadaCompra: number;
  valorTotalInventario: number;
  mensajeGeneral: string;
}

export interface Categoria {
  id: number;
  nombre: string;
  descripcion?: string;
  estado?: boolean;
  fechaRegistro?: string;
}

export interface Producto {
  id: number;
  nombre: string;
  sku: string;
  descripcion: string;
  precioCompra: number;
  precioVenta: number;
  stockActual: number;
  stockMinimo: number;
  estado: boolean;
  fechaRegistro: string;
  categoria: Categoria;
}

export interface RecomendacionStockResponse {
  productoId: number;
  nombreProducto: string;
  sku: string;
  stockActual: number;
  stockMinimo: number;
  nivelRiesgo: string;
  mensaje: string;
  cantidadRecomendadaCompra: number;
}

export interface Venta {
  id: number;
  fechaVenta: string;
  total: number;
  estado: string;
  observacion?: string;
}

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  private baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  obtenerDashboard(): Observable<DashboardInventarioResponse> {
    return this.http.get<DashboardInventarioResponse>(`${this.baseUrl}/ia/dashboard`);
  }

  obtenerProductos(): Observable<Producto[]> {
    return this.http.get<Producto[]>(`${this.baseUrl}/productos`);
  }

  obtenerRecomendacionesStock(): Observable<RecomendacionStockResponse[]> {
    return this.http.get<RecomendacionStockResponse[]>(`${this.baseUrl}/ia/recomendaciones-stock`);
  }

  obtenerVentas(): Observable<Venta[]> {
    return this.http.get<Venta[]>(`${this.baseUrl}/ventas`);
  }

  registrarVenta(venta: any): Observable<any> {
    return this.http.post<any>(`${this.baseUrl}/ventas`, venta);
  }

  crearProducto(producto: Producto): Observable<Producto> {
    return this.http.post<Producto>(`${this.baseUrl}/productos`, producto);
  }

  preguntarAsistente(pregunta: string): Observable<{ respuesta: string }> {
    return this.http.post<{ respuesta: string }>(`${this.baseUrl}/asistente/preguntar`, { pregunta });
  }
}
