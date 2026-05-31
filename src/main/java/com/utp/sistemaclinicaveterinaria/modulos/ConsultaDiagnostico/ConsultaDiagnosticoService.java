package com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico.ConsultaDiagnosticoDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico.ConsultaDiagnosticoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico.ConsultaDiagnosticoDTO.Request;
public interface ConsultaDiagnosticoService {
    List<ListItem> listar();
    Response obtenerPorId(Integer id);
    Response crear(Request request);
    Response actualizar(Integer id, Request request);
    void eliminar(Integer id);
}
