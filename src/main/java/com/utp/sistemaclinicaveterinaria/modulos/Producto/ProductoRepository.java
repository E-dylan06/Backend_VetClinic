package com.utp.sistemaclinicaveterinaria.modulos.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByFechaEliminacionIsNull();
    Optional<Producto> findByIdProductoAndFechaEliminacionIsNull(Integer idProducto);
}
