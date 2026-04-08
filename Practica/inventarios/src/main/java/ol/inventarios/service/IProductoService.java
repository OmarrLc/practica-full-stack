package ol.inventarios.service;

import ol.inventarios.dto.request.RequestActionProductDto;
import ol.inventarios.dto.response.ResponseActionDto;

public interface IProductoService {

    public ResponseActionDto addProducto(RequestActionProductDto producto);
    public ResponseActionDto getProductos();
    public ResponseActionDto getProducto(Integer idProducto);
    public ResponseActionDto updateProducto(RequestActionProductDto producto);
    public ResponseActionDto deleteProducto(Integer idProducto);

}
