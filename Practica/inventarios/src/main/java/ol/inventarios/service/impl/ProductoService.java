package ol.inventarios.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import ol.inventarios.dto.request.RequestActionProductDto;
import ol.inventarios.dto.response.ResponseActionDto;
import ol.inventarios.entity.Producto;
import ol.inventarios.service.IProductoService;
import ol.inventarios.utility.Utililty;

@Slf4j
@Service
public class ProductoService implements IProductoService{

    private Utililty utililty;

    public ProductoService(Utililty utililty) {
        this.utililty = utililty;
    }


    @Override
    public ResponseActionDto addProducto(RequestActionProductDto producto) {

        String codigoAccion = producto.getCodigoAccion();

        if (!codigoAccion.equals("A")) {
            return utililty.buildResponse("01", "AccionIncorrecta", null);
        }

        Producto nuevoProducto = Producto.builder()
                .descripcion(producto.getDescripcion())
                .existencia(producto.getExistencia())
                .precio(producto.getPrecio())
                .build();

        Producto productoGuardado = utililty.addProducto(nuevoProducto);

        if (productoGuardado == null) {
            return utililty.buildResponse("02", "No se ha podido guardar el producto", null);
        }

        return utililty.buildResponse("00", "Producto guardado correctamente", List.of(productoGuardado));
    }

    @Override
    public ResponseActionDto getProductos() {
        
        List<Producto> productos = utililty.getProductos();

        if (productos.isEmpty()) {
            return utililty.buildResponse("01", "No hay productos", null);
        }

        return utililty.buildResponse("00", "Productos obtenidos correctamente", productos);
    }

    @Override
    public ResponseActionDto getProducto(Integer idProducto) {
        Producto producto = utililty.getProducto(idProducto);

        if (producto == null) {
            return utililty.buildResponse("01", "No se ha encontrado el producto", null);
        }

        return utililty.buildResponse("00", "Producto obtenido correctamente", List.of(producto));  
    }

    @Override
    public ResponseActionDto updateProducto(RequestActionProductDto producto) {
        String codigoAccion = producto.getCodigoAccion();

        if (!codigoAccion.equals("U")) {
            return utililty.buildResponse("01", "AccionIncorrecta", null);
        }

        Producto productoAModificar = Producto.builder()
                .idProducto(producto.getIdProducto())
                .descripcion(producto.getDescripcion())
                .existencia(producto.getExistencia())
                .precio(producto.getPrecio())
                .build();

        Integer countUodate = utililty.updateProducto(productoAModificar);

        if (countUodate == 0) {
            return utililty.buildResponse("02", "No se ha podido actualizar el producto", null);
        }

        return utililty.buildResponse("00", "Producto actualizado correctamente", List.of(productoAModificar));
    }

    @Override
    public ResponseActionDto deleteProducto(Integer idProducto) {

        utililty.deleteProducto(idProducto);

        return utililty.buildResponse("00", "Producto eliminado correctamente", null);
    }

}
