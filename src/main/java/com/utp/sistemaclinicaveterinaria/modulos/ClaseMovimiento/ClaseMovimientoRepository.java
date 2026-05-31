package com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface ClaseMovimientoRepository extends JpaRepository<ClaseMovimiento, Integer> {
}
