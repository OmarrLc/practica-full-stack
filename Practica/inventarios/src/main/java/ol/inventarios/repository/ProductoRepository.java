package ol.inventarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import ol.inventarios.entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Producto P SET P.descripcion = :descripcion, P.existencia = :existencia, P.precio = :precio WHERE P.idProducto = :idProducto")
    int updateProductoById(Integer idProducto, String descripcion, Integer existencia, Double precio);

}
