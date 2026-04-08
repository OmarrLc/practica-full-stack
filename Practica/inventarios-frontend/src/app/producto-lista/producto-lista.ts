import { ChangeDetectorRef, Component, inject, OnInit, Injectable } from '@angular/core';
import { RespuestaBackend } from '../model/respuesta-backend.model';
import { Producto } from '../servicios/producto';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-producto-lista',
  imports: [],
  templateUrl: './producto-lista.html'
})
export class ProductoLista implements OnInit {

  respuestaBackend: RespuestaBackend = {
    codigoRespuesta: '',
    descripcionRespuesta: '',
    fechaHora: '',
    productos: []
  };

  private productoService = inject(Producto);
  private enrutador = inject(Router)
  private cdr = inject(ChangeDetectorRef); 

  ngOnInit() {
    this.obtenerProductos();
  }

  obtenerProductos() {
    this.productoService.obtenerProductos().subscribe({
      next: (datos) => {
        this.respuestaBackend = datos;
        console.log("Productos obtenidos:", this.respuestaBackend);
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error al obtener los productos:', error);
      }
    });
  }

  editarProducto(idProducto: number) {
    this.enrutador.navigate(['editar-producto', idProducto]);
  }

  eliminarProducto(idProducto: number) {
    this.productoService.EliminarProducto(idProducto).subscribe({
      next: (datos) => this.obtenerProductos(),
      error: (error) => console.error('Error al eliminar el producto:', error)
    });
  }

}
