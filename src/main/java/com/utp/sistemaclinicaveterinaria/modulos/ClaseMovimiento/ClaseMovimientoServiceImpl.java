package com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento.ClaseMovimientoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento.ClaseMovimientoDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.ClaseMovimiento.ClaseMovimientoDTO.ListItem;
@Service
public class ClaseMovimientoServiceImpl implements ClaseMovimientoService {
    private final ClaseMovimientoRepository repository;
    public ClaseMovimientoServiceImpl(ClaseMovimientoRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findAll().stream().map(e -> new ListItem(e.getIdClaseMovimiento(), e.getDescripcion())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        ClaseMovimiento e = repository.findById(id).orElseThrow(() -> new ApiException("ClaseMovimiento no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        ClaseMovimiento e = new ClaseMovimiento();
        e.setDescripcion(request.descripcion());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        ClaseMovimiento e = repository.findById(id).orElseThrow(() -> new ApiException("ClaseMovimiento no encontrado", "NOT_FOUND"));
        e.setDescripcion(request.descripcion());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        ClaseMovimiento e = repository.findById(id).orElseThrow(() -> new ApiException("ClaseMovimiento no encontrado", "NOT_FOUND"));
        repository.delete(e);
    }
    private Response toResponse(ClaseMovimiento e) { return new Response(e.getIdClaseMovimiento(), e.getDescripcion()); }
}
