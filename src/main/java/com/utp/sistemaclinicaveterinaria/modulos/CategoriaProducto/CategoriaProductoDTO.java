package com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface CategoriaProductoDTO {
    record Request(
                 String nombre,
                 String descripcion,
                 Integer idAsociado,
                 Boolean estado
    ) {}
    record Response(
                 Integer idCategoriaProducto,
                 String nombre,
                 String descripcion,
                 Integer idAsociado,
                 LocalDateTime fechaCreada,
                 LocalDateTime fechaModificada,
                 LocalDateTime fechaEliminada,
                 Boolean estado,
                 Integer idEmpleadoCreador,
                 Integer idEmpleadoModificador,
                 Integer idEmpleadoEliminador
    ) {}
    record ListItem(
                 Integer idCategoriaProducto,
                 String nombre,
                 String descripcion,
                 LocalDateTime fechaCreada,
                 Boolean estado
    ) {}
    record ListResponse(List<ListItem> items) {}
}
