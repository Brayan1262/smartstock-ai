import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Producto } from '../../services/api.service';

export interface VentaItem {
  productoId: number;
  nombre: string;
  sku: string;
  stockDisponible: number;
  cantidad: number;
  precioUnitario: number;
  subtotal: number;
}

@Component({
  selector: 'app-ventas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './ventas.html',
  styleUrls: ['./ventas.css']
})
export class VentasComponent implements OnInit {

  productos: Producto[] = [];
  carrito: VentaItem[] = [];

  productoSeleccionadoId: number | null = null;
  cantidad = 1;
  observacion = 'Venta registrada desde SmartStock AI';

  cargando = false;
  guardando = false;
  mensajeExito = '';
  mensajeError = '';

  constructor(private apiService: ApiService) {}

  ngOnInit(): void {
    this.cargarProductos();
  }

  cargarProductos(): void {
    this.cargando = true;
    this.mensajeError = '';

    this.apiService.obtenerProductos().subscribe({
      next: (data) => {
        this.productos = data.filter(producto => producto.estado === true);
        this.cargando = false;
      },
      error: () => {
        this.mensajeError = 'No se pudieron cargar los productos. Verifica que el backend esté funcionando.';
        this.cargando = false;
      }
    });
  }

  obtenerProductoSeleccionado(): any {
    return this.productos.find(p => p.id === Number(this.productoSeleccionadoId));
  }

  agregarProducto(): void {
    this.mensajeExito = '';
    this.mensajeError = '';

    const producto = this.obtenerProductoSeleccionado();

    if (!producto) {
      this.mensajeError = 'Selecciona un producto para continuar.';
      return;
    }

    if (!Number.isInteger(this.cantidad) || this.cantidad <= 0) {
      this.mensajeError = 'La cantidad debe ser un número entero mayor a 0.';
      return;
    }

    if (producto.stockActual <= 0) {
      this.mensajeError = 'El producto no tiene stock disponible.';
      return;
    }

    const itemExistente = this.carrito.find(item => item.productoId === producto.id);

    if (itemExistente) {
      const cantidadDisponible = producto.stockActual - itemExistente.cantidad;
      if (this.cantidad > cantidadDisponible) {
        this.mensajeError = `No puedes agregar ${this.cantidad} unidades. Solo quedan ${cantidadDisponible} disponibles.`;
        return;
      }

      itemExistente.cantidad += this.cantidad;
      itemExistente.subtotal = itemExistente.cantidad * itemExistente.precioUnitario;
    } else {
      if (this.cantidad > producto.stockActual) {
        this.mensajeError = `No hay stock suficiente. Stock disponible: ${producto.stockActual}`;
        return;
      }

      this.carrito.push({
        productoId: producto.id,
        nombre: producto.nombre,
        sku: producto.sku,
        stockDisponible: producto.stockActual,
        cantidad: this.cantidad,
        precioUnitario: producto.precioVenta,
        subtotal: this.cantidad * producto.precioVenta
      });
    }

    this.mensajeExito = `${producto.nombre} se agregó al carrito.`;
    this.productoSeleccionadoId = null;
    this.cantidad = 1;
  }

  eliminarProducto(index: number): void {
    this.carrito.splice(index, 1);
  }

  calcularTotal(): number {
    return this.carrito.reduce((total, item) => total + item.subtotal, 0);
  }

  registrarVenta(): void {
    this.mensajeExito = '';
    this.mensajeError = '';

    if (this.carrito.length === 0) {
      this.mensajeError = 'Agrega al menos un producto al carrito.';
      return;
    }

    const venta = {
      observacion: this.observacion,
      detalles: this.carrito.map(item => ({
        productoId: item.productoId,
        cantidad: item.cantidad
      }))
    };

    this.guardando = true;

    this.apiService.registrarVenta(venta).subscribe({
      next: () => {
        this.mensajeExito = 'Venta registrada correctamente. El stock fue actualizado.';
        this.carrito = [];
        this.observacion = 'Venta registrada desde SmartStock AI';
        this.guardando = false;
        this.cargarProductos();
      },
      error: () => {
        this.mensajeError = 'No se pudo registrar la venta. Verifica el stock o la conexión con el backend.';
        this.guardando = false;
      }
    });
  }
}