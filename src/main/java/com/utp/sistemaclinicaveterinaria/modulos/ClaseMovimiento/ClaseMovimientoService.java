package com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento.ClaseMovimientoDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento.ClaseMovimientoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento.ClaseMovimientoDTO.Request;
public interface ClaseMovimientoService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
