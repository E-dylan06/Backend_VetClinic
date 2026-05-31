package com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface MotivoMovimientoDTO {
    record Request(
                 String descripcion
    ) {}
    record Response(
                 Integer idMotivoMovimiento,
                 String descripcion
    ) {}
    record ListItem(
                 Integer idMotivoMovimiento,
                 String descripcion
    ) {}
    record ListResponse(List<ListItem> items) {}
}
