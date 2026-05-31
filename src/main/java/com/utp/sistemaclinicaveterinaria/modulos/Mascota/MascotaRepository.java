package com.utp.sistemaclinicaveterinaria.modulos.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Integer> {
    List<Mascota> findByFechaEliminacionIsNull();
    Optional<Mascota> findByIdMascotaAndFechaEliminacionIsNull(Integer idMascota);
}
