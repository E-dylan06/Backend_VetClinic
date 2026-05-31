package com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.time.LocalDateTime;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico.ConsultaDiagnosticoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico.ConsultaDiagnosticoDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.ConsultaDiagnostico.ConsultaDiagnosticoDTO.ListItem;
@Service
public class ConsultaDiagnosticoServiceImpl implements ConsultaDiagnosticoService {
    private final ConsultaDiagnosticoRepository repository;
    public ConsultaDiagnosticoServiceImpl(ConsultaDiagnosticoRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findByFechaEliminacionIsNull().stream().map(e -> new ListItem(e.getIdDiagnostico(), e.getFechaCreacion())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        ConsultaDiagnostico e = repository.findByIdDiagnosticoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("ConsultaDiagnostico no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        ConsultaDiagnostico e = new ConsultaDiagnostico();
        e.setIdConsulta(request.idConsulta());
        e.setIdDiagnosticoCatalogo(request.idDiagnosticoCatalogo());
        e.setFechaCreacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        ConsultaDiagnostico e = repository.findByIdDiagnosticoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("ConsultaDiagnostico no encontrado", "NOT_FOUND"));
        e.setIdConsulta(request.idConsulta());
        e.setIdDiagnosticoCatalogo(request.idDiagnosticoCatalogo());
        e.setFechaModificacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        ConsultaDiagnostico e = repository.findByIdDiagnosticoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("ConsultaDiagnostico no encontrado", "NOT_FOUND"));
        e.setFechaEliminacion(LocalDateTime.now());
        repository.save(e);
    }
    private Response toResponse(ConsultaDiagnostico e) { return new Response(e.getIdDiagnostico(), e.getIdConsulta(), e.getIdDiagnosticoCatalogo(), e.getFechaCreacion(), e.getFechaModificacion(), e.getFechaEliminacion(), e.getIdEmpleadoCreador(), e.getIdEmpleadoModificador(), e.getIdEmpleadoEliminador()); }
}
