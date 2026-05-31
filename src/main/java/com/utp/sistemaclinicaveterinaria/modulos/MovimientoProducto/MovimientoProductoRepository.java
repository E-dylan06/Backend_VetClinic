package com.utp.sistemaclinicaveterinaria.modulos.MovimientoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface MovimientoProductoRepository extends JpaRepository<MovimientoProducto, Integer> {
    List<MovimientoProducto> findByFechaEliminacionIsNull();
    Optional<MovimientoProducto> findByIdMovimientoAndFechaEliminacionIsNull(Integer idMovimiento);
}
