package com.utp.sistemaclinicaveterinaria.modulos.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {
    List<Venta> findByFechaEliminacionIsNull();
    Optional<Venta> findByIdVentaAndFechaEliminacionIsNull(Integer idVenta);
}
