import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { Producto } from '../servicios/producto';
import { PeticionBackend } from '../model/peticion-backend.model';
import { ActivatedRoute, Router } from '@angular/router';
import { RespuestaBackend } from '../model/respuesta-backend.model';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-producto',
  imports: [FormsModule],
  templateUrl: './editar-producto.html'
})
export class EditarProducto {
  private productoService = inject(Producto);
  private route = inject(ActivatedRoute);
  private enrutador = inject(Router);
  private idProducto!: number;
  peticion: PeticionBackend = new PeticionBackend();
  private cdr = inject(ChangeDetectorRef);

  respuesta: RespuestaBackend = {
    codigoRespuesta: '',
    descripcionRespuesta: '',
    fechaHora: '',
    productos: []
  };

  constructor() {
    this.peticion.codigoAccion = 'U';
  }

  ngOnInit() {
    this.idProducto = this.route.snapshot.params['id'];
    this.productoService.ObtenerProductoPorId(this.idProducto).subscribe({
      next: (datos) => {
        console.log('Producto obtenido por ID:', datos);
        this.peticion.idProducto = datos.productos[0].idProducto;
        this.peticion.descripcion = datos.productos[0].descripcion;
        this.peticion.precio = datos.productos[0].precio;
        this.peticion.existencia = datos.productos[0].existencia;
        this.cdr.detectChanges(); 
      },
      error: (error) => console.error('Error al obtener el producto por ID:', error)
    });
  }

  onSubmit() {

    this.guardarProducto();
  }

  guardarProducto() {
    this.productoService.EditarProducto(this.peticion).subscribe({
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

