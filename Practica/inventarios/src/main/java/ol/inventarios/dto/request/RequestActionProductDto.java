package ol.inventarios.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class RequestActionProductDto {

    String codigoAccion;
    Integer idProducto;
    String descripcion;
    Double precio;
    Integer existencia;

}
