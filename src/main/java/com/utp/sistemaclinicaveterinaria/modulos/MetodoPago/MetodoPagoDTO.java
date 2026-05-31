package com.utp.sistemaclinicaveterinaria.modulos.MetodoPago;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface MetodoPagoDTO {
    record Request(
                 String nombre,
                 String descripcion,
                 Boolean estado
    ) {}
    record Response(
                 Integer idMetodoPago,
                 String nombre,
                 String descripcion,
                 Boolean estado
    ) {}
    record ListItem(
                 Integer idMetodoPago,
                 String nombre,
                 String descripcion,
                 Boolean estado
    ) {}
    record ListResponse(List<ListItem> items) {}
}
