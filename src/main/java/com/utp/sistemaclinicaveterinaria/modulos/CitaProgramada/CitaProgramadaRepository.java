package com.utp.sistemaclinicaveterinaria.modulos.CitaProgramada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface CitaProgramadaRepository extends JpaRepository<CitaProgramada, Integer> {
    List<CitaProgramada> findByFechaEliminacionIsNull();
    Optional<CitaProgramada> findByIdCitaProgramadaAndFechaEliminacionIsNull(Integer idCitaProgramada);
}
