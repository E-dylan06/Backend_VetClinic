package com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
@Repository
public interface SuperAdminRepository extends JpaRepository<SuperAdmin, Integer> {
    List<SuperAdmin> findByFechaEliminacionIsNull();
    Optional<SuperAdmin> findByIdSuperAndFechaEliminacionIsNull(Integer idSuper);
}
