package com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface ClaseMovimientoDTO {
    record Request(
                 String descripcion
    ) {}
    record Response(
                 Integer idClaseMovimiento,
                 String descripcion
    ) {}
    record ListItem(
                 Integer idClaseMovimiento,
                 String descripcion
    ) {}
    record ListResponse(List<ListItem> items) {}
}
