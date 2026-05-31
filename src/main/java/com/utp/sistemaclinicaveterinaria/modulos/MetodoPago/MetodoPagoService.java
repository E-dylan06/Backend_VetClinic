package com.utp.sistemaclinicaveterinaria.modulos.MetodoPago;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.MetodoPago.MetodoPagoDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.MetodoPago.MetodoPagoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.MetodoPago.MetodoPagoDTO.Request;
public interface MetodoPagoService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
