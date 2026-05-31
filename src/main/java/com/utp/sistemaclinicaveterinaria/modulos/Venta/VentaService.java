package com.utp.sistemaclinicaveterinaria.modulos.Venta;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.Venta.VentaDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.Venta.VentaDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.Venta.VentaDTO.Request;
public interface VentaService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
