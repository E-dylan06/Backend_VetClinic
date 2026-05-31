package com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle.VentaDetalleDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle.VentaDetalleDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle.VentaDetalleDTO.Request;
public interface VentaDetalleService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
