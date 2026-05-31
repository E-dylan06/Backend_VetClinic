package com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin.SuperAdminDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin.SuperAdminDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin.SuperAdminDTO.Request;
public interface SuperAdminService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
