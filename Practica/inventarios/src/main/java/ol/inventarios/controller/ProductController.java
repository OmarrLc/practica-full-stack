package ol.inventarios.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ol.inventarios.dto.request.RequestActionProductDto;
import ol.inventarios.dto.response.ResponseActionDto;
import ol.inventarios.service.impl.ProductoService;

@RestController
@RequestMapping("/api/v1/inventario")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Productos")
public class ProductController {

    private ProductoService productoService;

    public ProductController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @Operation(summary = "Crear un producto")
    @PostMapping("/addProducto")
    public ResponseEntity<ResponseActionDto> addProducto(@RequestBody RequestActionProductDto productoDto) {
        return ResponseEntity.ok(productoService.addProducto(productoDto));
    }

    @Operation(summary = "Obtener productos")
    @GetMapping("/productos")
    public ResponseEntity<ResponseActionDto> getProductos() {
        return ResponseEntity.ok(productoService.getProductos());
    }

    @Operation(summary = "Obtener un producto")
    @GetMapping("/producto/{id}") 
    public ResponseEntity<ResponseActionDto> getProducto(@PathVariable Integer id) { 
        return ResponseEntity.ok(productoService.getProducto(id));
    }

    @Operation(summary = "Actualizar un producto")
    @PutMapping("/updateProducto")
    public ResponseEntity<ResponseActionDto> updateProducto(@RequestBody RequestActionProductDto productoDto) {
        return ResponseEntity.ok(productoService.updateProducto(productoDto));
    }

    @Operation(summary = "Eliminar un producto")
    @DeleteMapping("/deleteProducto/{id}")
    public ResponseEntity<ResponseActionDto> deleteProducto(@PathVariable Integer id) {
        return ResponseEntity.ok(productoService.deleteProducto(id));
    }

}
