package com.utp.sistemaclinicaveterinaria.modulos.MovimientoProducto;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface MovimientoProductoDTO {
    record Request(
                 Integer idProducto,
                 Integer idClaseMovimiento,
                 Integer cantidad,
                 Integer stockAnterior,
                 Integer stockNuevo,
                 Integer idMotivoMovimiento,
                 Integer idAsociado
    ) {}
    record Response(
                 Integer idMovimiento,
                 Integer idProducto,
                 Integer idClaseMovimiento,
                 Integer cantidad,
                 Integer stockAnterior,
                 Integer stockNuevo,
                 Integer idMotivoMovimiento,
                 LocalDateTime fechaCreacion,
                 LocalDateTime fechaModificacion,
                 LocalDateTime fechaEliminacion,
                 Integer idAsociado,
                 Integer idEmpleadoCreador,
                 Integer idEmpleadoModificador,
                 Integer idEmpleadoEliminador
    ) {}
    record ListItem(
                 Integer idMovimiento,
                 LocalDateTime fechaCreacion
    ) {}
    record ListResponse(List<ListItem> items) {}
}
