import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService, Producto } from '../../services/api.service';

interface NuevoProductoForm {
  nombre: string;
  sku: string;
  descripcion?: string;
  precioCompra: number | null;
  precioVenta: number | null;
  stockActual: number | null;
  stockMinimo: number | null;
}

@Component({
  selector: 'app-productos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './productos.html',
  styleUrls: ['./productos.css']
})

export class ProductosComponent {
  loading = true;
  error = '';
  productos: Producto[] = [];
  filtro = '';
  creandoProducto = false;
  productoStatus = '';
  nuevoProducto: NuevoProductoForm = {
    nombre: '',
    sku: '',
    descripcion: '',
    precioCompra: null,
    precioVenta: null,
    stockActual: null,
    stockMinimo: null
  };

  constructor(private api: ApiService) {
    this.cargarProductos();
  }

  cargarProductos(): void {
    this.loading = true;
    this.error = '';

    this.api.obtenerProductos().subscribe({
      next: data => {
        this.productos = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudo cargar la lista de productos. Verifica el backend.';
        this.loading = false;
      }
    });
  }

  get productosFiltrados(): Producto[] {
    const valor = this.filtro.trim().toLowerCase();
    if (!valor) {
      return this.productos;
    }

    return this.productos.filter(producto =>
      producto.nombre.toLowerCase().includes(valor) || producto.sku.toLowerCase().includes(valor)
    );
  }

  formatearMoneda(value: number): string {
    return new Intl.NumberFormat('es-PE', {
      style: 'currency',
      currency: 'PEN'
    }).format(value);
  }

  crearProducto(): void {
    if (!this.nuevoProducto.nombre || !this.nuevoProducto.sku || this.nuevoProducto.precioCompra == null || this.nuevoProducto.precioVenta == null || this.nuevoProducto.stockActual == null || this.nuevoProducto.stockMinimo == null) {
      this.productoStatus = 'Completa los campos obligatorios antes de crear el producto.';
      return;
    }

    this.creandoProducto = true;
    this.productoStatus = '';

    const productoPayload = {
      nombre: this.nuevoProducto.nombre,
      sku: this.nuevoProducto.sku,
      descripcion: this.nuevoProducto.descripcion,
      precioCompra: this.nuevoProducto.precioCompra,
      precioVenta: this.nuevoProducto.precioVenta,
      stockActual: this.nuevoProducto.stockActual,
      stockMinimo: this.nuevoProducto.stockMinimo,
      estado: true,
      categoria: null
    };

    this.api.crearProducto(productoPayload as any).subscribe({
      next: (resp) => {
        this.productoStatus = `Producto '${resp.nombre}' creado correctamente.`;
        this.nuevoProducto = {
          nombre: '',
          sku: '',
          descripcion: '',
          precioCompra: null,
          precioVenta: null,
          stockActual: null,
          stockMinimo: null
        };
        this.creandoProducto = false;
        this.cargarProductos();
      },
      error: () => {
        this.productoStatus = 'No se pudo crear el producto. Revisa los datos e intenta nuevamente.';
        this.creandoProducto = false;
      }
    });
  }

  obtenerClaseStock(producto: Producto): string {
    return producto.stockActual <= producto.stockMinimo ? 'stock-bajo' : '';
  }
}
