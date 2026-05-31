package com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface ConsultaDiagnosticoDTO {
    record Request(
                 Integer idConsulta,
                 Integer idDiagnosticoCatalogo
    ) {}
    record Response(
                 Integer idDiagnostico,
                 Integer idConsulta,
                 Integer idDiagnosticoCatalogo,
                 LocalDateTime fechaCreacion,
                 LocalDateTime fechaModificacion,
                 LocalDateTime fechaEliminacion,
                 Integer idEmpleadoCreador,
                 Integer idEmpleadoModificador,
                 Integer idEmpleadoEliminador
    ) {}
    record ListItem(
                 Integer idDiagnostico,
                 LocalDateTime fechaCreacion
    ) {}
    record ListResponse(List<ListItem> items) {}
}
