package com.utp.sistemaclinicaveterinaria.modulos.DiagnosticoCatalogo;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.DiagnosticoCatalogo.DiagnosticoCatalogoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.DiagnosticoCatalogo.DiagnosticoCatalogoDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.DiagnosticoCatalogo.DiagnosticoCatalogoDTO.ListItem;
@Service
public class DiagnosticoCatalogoServiceImpl implements DiagnosticoCatalogoService {
    private final DiagnosticoCatalogoRepository repository;
    public DiagnosticoCatalogoServiceImpl(DiagnosticoCatalogoRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findAll().stream().map(e -> new ListItem(e.getIdDiagnosticoCatalogo(), e.getCodigoDiagnostico(), e.getNombreDiagnostico(), e.getDescripcion())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        DiagnosticoCatalogo e = repository.findById(id).orElseThrow(() -> new ApiException("DiagnosticoCatalogo no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        DiagnosticoCatalogo e = new DiagnosticoCatalogo();
        e.setCodigoDiagnostico(request.codigoDiagnostico());
        e.setNombreDiagnostico(request.nombreDiagnostico());
        e.setDescripcion(request.descripcion());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        DiagnosticoCatalogo e = repository.findById(id).orElseThrow(() -> new ApiException("DiagnosticoCatalogo no encontrado", "NOT_FOUND"));
        e.setCodigoDiagnostico(request.codigoDiagnostico());
        e.setNombreDiagnostico(request.nombreDiagnostico());
        e.setDescripcion(request.descripcion());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        DiagnosticoCatalogo e = repository.findById(id).orElseThrow(() -> new ApiException("DiagnosticoCatalogo no encontrado", "NOT_FOUND"));
        repository.delete(e);
    }
    private Response toResponse(DiagnosticoCatalogo e) { return new Response(e.getIdDiagnosticoCatalogo(), e.getCodigoDiagnostico(), e.getNombreDiagnostico(), e.getDescripcion()); }
}
