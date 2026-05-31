package com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface ConsultaDiagnosticoRepository extends JpaRepository<ConsultaDiagnostico, Integer> {
    List<ConsultaDiagnostico> findByFechaEliminacionIsNull();
    Optional<ConsultaDiagnostico> findByIdDiagnosticoAndFechaEliminacionIsNull(Integer idDiagnostico);
}
