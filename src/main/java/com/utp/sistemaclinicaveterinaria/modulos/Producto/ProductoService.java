package com.utp.sistemaclinicaveterinaria.modulos.Producto;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.Producto.ProductoDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.Producto.ProductoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.Producto.ProductoDTO.Request;
public interface ProductoService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
