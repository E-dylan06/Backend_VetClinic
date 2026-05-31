package com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface CategoriaProductoRepository extends JpaRepository<CategoriaProducto, Integer> {
    List<CategoriaProducto> findByFechaEliminadaIsNull();
    Optional<CategoriaProducto> findByIdCategoriaProductoAndFechaEliminadaIsNull(Integer idCategoriaProducto);
}
