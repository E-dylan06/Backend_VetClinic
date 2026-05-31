package com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto.CategoriaProductoDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto.CategoriaProductoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto.CategoriaProductoDTO.Request;
public interface CategoriaProductoService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
