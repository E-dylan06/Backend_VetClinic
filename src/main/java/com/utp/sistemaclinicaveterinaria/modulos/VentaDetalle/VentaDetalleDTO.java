package com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface VentaDetalleDTO {
    record Request(
                 Integer idVenta,
                 Integer idProducto,
                 Integer idServicio,
                 Integer cantidad,
                 BigDecimal precioUnitario,
                 BigDecimal subtotal
    ) {}
    record Response(
                 Integer idVentaDetalle,
                 Integer idVenta,
                 Integer idProducto,
                 Integer idServicio,
                 Integer cantidad,
                 BigDecimal precioUnitario,
                 BigDecimal subtotal,
                 LocalDateTime fechaCreacion,
                 LocalDateTime fechaModificacion,
                 LocalDateTime fechaEliminacion,
                 Integer idEmpleadoCreador,
                 Integer idEmpleadoModificador,
                 Integer idEmpleadoEliminador
    ) {}
    record ListItem(
                 Integer idVentaDetalle,
                 LocalDateTime fechaCreacion
    ) {}
    record ListResponse(List<ListItem> items) {}
}
