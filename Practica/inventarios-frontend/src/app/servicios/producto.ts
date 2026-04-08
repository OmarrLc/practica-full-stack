import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { RespuestaBackend } from '../model/respuesta-backend.model';
import { PeticionBackend } from '../model/peticion-backend.model';

@Injectable({
  providedIn: 'root',
})
export class Producto {
  private urlBase = 'http://localhost:8080/api/v1/inventario';

  constructor(private clienteHttp: HttpClient) { }

  obtenerProductos(): Observable<RespuestaBackend>{
    console.log("Obteniendo productos desde el servicio...");   
    console.log("URL de la API: " + this.urlBase + "/productos");
    return this.clienteHttp.get<RespuestaBackend>(this.urlBase+"/productos");
  }

  AgregarProducto(peticion: PeticionBackend): Observable<RespuestaBackend>{
    console.log("Agregando producto desde el servicio...");   
    console.log("URL de la API: " + this.urlBase + "/addProducto");
    return this.clienteHttp.post<RespuestaBackend>(this.urlBase+"/addProducto", peticion);
  }

  ObtenerProductoPorId(id: number): Observable<RespuestaBackend>{
    console.log("Obteniendo producto por ID desde el servicio...");   
    console.log("URL de la API: " + this.urlBase + "/producto/" + id);
    return this.clienteHttp.get<RespuestaBackend>(this.urlBase+"/producto/" + id);
  }

  EditarProducto(peticion: PeticionBackend): Observable<RespuestaBackend>{
    console.log("Editando producto desde el servicio...");   
    console.log("URL de la API: " + this.urlBase + "/updateProducto");
    return this.clienteHttp.put<RespuestaBackend>(this.urlBase+"/updateProducto", peticion);
  }

  EliminarProducto(id: number): Observable<RespuestaBackend>{
    console.log("Eliminando producto desde el servicio...");   
    console.log("URL de la API: " + this.urlBase + "/deleteProducto"+ id);  
    return this.clienteHttp.delete<RespuestaBackend>(this.urlBase+"/deleteProducto/"+id);
  }

}
