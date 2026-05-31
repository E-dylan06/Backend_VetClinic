package com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface MotivoMovimientoRepository extends JpaRepository<MotivoMovimiento, Integer> {
}
