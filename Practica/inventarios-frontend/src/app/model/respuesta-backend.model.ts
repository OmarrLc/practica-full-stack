import { Producto } from './producto.model';

export class RespuestaBackend {
    codigoRespuesta!: string;
    descripcionRespuesta!: string;
    fechaHora!: string;
    productos!: Producto[];
}
