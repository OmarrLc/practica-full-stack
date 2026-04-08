package ol.inventarios.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ol.inventarios.entity.Producto;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ResponseActionDto {

    String codigoRespuesta;
    String descripcionRespuesta;
    String fechaHora;
    List<Producto> productos;

}
