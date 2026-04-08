package ol.inventarios.utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Component;

import ol.inventarios.dto.response.ResponseActionDto;
import ol.inventarios.entity.Producto;
import ol.inventarios.repository.ProductoRepository;

@Component
public class Utililty {

    private ProductoRepository productoRepository;

    public Utililty(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public String getCurrentTime() {
        LocalDateTime fecha = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String fechaFormateada = fecha.format(formatter);
        return fechaFormateada;
    }

    public ResponseActionDto buildResponse(String codigoRespuesta, String descripcionRespuesta, List<Producto> productos) {
        return ResponseActionDto.builder()
                .codigoRespuesta(codigoRespuesta)
                .descripcionRespuesta(descripcionRespuesta)
                .fechaHora(getCurrentTime())
                .productos(productos)
                .build();
    }

    public List<Producto> getProductos() {
        return productoRepository.findAll();
    }

    public Producto getProducto(Integer idProducto) {
        return productoRepository.findById(idProducto).orElse(null);
    }

    public Producto addProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public void deleteProducto(Integer idProducto) {
        productoRepository.deleteById(idProducto);
    }

    public Integer updateProducto(Producto producto) {
        return productoRepository.updateProductoById(producto.getIdProducto(), producto.getDescripcion(), producto.getExistencia(), producto.getPrecio());
    }

}
