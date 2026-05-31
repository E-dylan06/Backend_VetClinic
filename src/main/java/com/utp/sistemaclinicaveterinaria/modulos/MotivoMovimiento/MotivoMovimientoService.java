package com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento.MotivoMovimientoDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento.MotivoMovimientoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento.MotivoMovimientoDTO.Request;
public interface MotivoMovimientoService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
