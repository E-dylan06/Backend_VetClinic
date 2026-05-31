package com.utp.sistemaclinicaveterinaria.modulos.DiagnosticoCatalogo;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface DiagnosticoCatalogoDTO {
    record Request(
                 String codigoDiagnostico,
                 String nombreDiagnostico,
                 String descripcion
    ) {}
    record Response(
                 Integer idDiagnosticoCatalogo,
                 String codigoDiagnostico,
                 String nombreDiagnostico,
                 String descripcion
    ) {}
    record ListItem(
                 Integer idDiagnosticoCatalogo,
                 String codigoDiagnostico,
                 String nombreDiagnostico,
                 String descripcion
    ) {}
    record ListResponse(List<ListItem> items) {}
}
