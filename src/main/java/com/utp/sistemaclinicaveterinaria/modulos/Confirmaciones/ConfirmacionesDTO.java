package com.utp.sistemaclinicaveterinaria.modulos.Confirmaciones;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface ConfirmacionesDTO {
    record Request(
                 String descripcion
    ) {}
    record Response(
                 Integer idConfirmacion,
                 String descripcion
    ) {}
    record ListItem(
                 Integer idConfirmacion,
                 String descripcion
    ) {}
    record ListResponse(List<ListItem> items) {}
}
