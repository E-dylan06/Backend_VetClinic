package com.utp.sistemaclinicaveterinaria.modulos.DiagnosticoCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface DiagnosticoCatalogoRepository extends JpaRepository<DiagnosticoCatalogo, Integer> {
}
