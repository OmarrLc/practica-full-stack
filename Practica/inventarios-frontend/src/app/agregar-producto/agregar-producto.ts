import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { PeticionBackend } from '../model/peticion-backend.model';
import { Producto } from '../servicios/producto';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-agregar-producto',
  imports: [FormsModule],
  templateUrl: './agregar-producto.html'
})
export class AgregarProducto {
  peticion: PeticionBackend = new PeticionBackend();
  

  private productoService = inject(Producto);
  private enrutador = inject(Router);
  constructor() {
    this.peticion.codigoAccion = 'A'; 
    this.peticion.idProducto = 0; 
  }

  onSubmit() {
    this.guardarProducto();
  }

  guardarProducto() {
    this.productoService.AgregarProducto(this.peticion).subscribe({
      next: (datos) => {
        if (datos.codigoRespuesta === '00') {
          Swal.fire({
            title: '¡Guardado!',
            text: datos.descripcionRespuesta,
            icon: 'success',
            confirmButtonText: 'Aceptar',
            confirmButtonColor: '#3085d6'
          }).then(() => {
            this.enrutador.navigate(['productos']);
          });
        } else {
          Swal.fire({
            title: 'Atención',
            text: datos.descripcionRespuesta || 'No se pudo completar la acción',
            icon: 'warning',
            confirmButtonColor: '#f8bb86'
          });
        }
      },
      error: (error) => {
        // ERROR DE RED / SERVIDOR CAÍDO
        console.error('Error al agregar el producto:', error);
        Swal.fire({
          title: 'Error Técnico',
          text: 'No hay comunicación con el servidor. Intenta más tarde.',
          icon: 'error'
        });
      }
    });
  }

}
