package com.utp.sistemaclinicaveterinaria.modulos.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface AtencionRepository extends JpaRepository<Atencion, Integer> {
    List<Atencion> findByFechaEliminacionIsNull();
    Optional<Atencion> findByIdAtencionAndFechaEliminacionIsNull(Integer idAtencion);
}
