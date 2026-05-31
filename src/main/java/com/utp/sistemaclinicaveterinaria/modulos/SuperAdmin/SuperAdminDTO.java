package com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin;
import java.time.*;
import java.math.BigDecimal;
import java.util.List;
public interface SuperAdminDTO {
    record Request(
                 String correo,
                 String contrasena,
                 Boolean estado
    ) {}
    record Response(
                 Integer idSuper,
                 String correo,
                 String contrasena,
                 LocalDateTime fechaCreacion,
                 Boolean estado,
                 LocalDateTime fechaModificacion,
                 LocalDateTime fechaEliminacion
    ) {}
    record ListItem(
                 Integer idSuper,
                 String correo,
                 String contrasena,
                 LocalDateTime fechaCreacion,
                 Boolean estado
    ) {}
    record ListResponse(List<ListItem> items) {}
}
