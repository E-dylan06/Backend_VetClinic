package com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento.MotivoMovimientoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento.MotivoMovimientoDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.MotivoMovimiento.MotivoMovimientoDTO.ListItem;
@Service
public class MotivoMovimientoServiceImpl implements MotivoMovimientoService {
    private final MotivoMovimientoRepository repository;
    public MotivoMovimientoServiceImpl(MotivoMovimientoRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findAll().stream().map(e -> new ListItem(e.getIdMotivoMovimiento(), e.getDescripcion())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        MotivoMovimiento e = repository.findById(id).orElseThrow(() -> new ApiException("MotivoMovimiento no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        MotivoMovimiento e = new MotivoMovimiento();
        e.setDescripcion(request.descripcion());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        MotivoMovimiento e = repository.findById(id).orElseThrow(() -> new ApiException("MotivoMovimiento no encontrado", "NOT_FOUND"));
        e.setDescripcion(request.descripcion());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        MotivoMovimiento e = repository.findById(id).orElseThrow(() -> new ApiException("MotivoMovimiento no encontrado", "NOT_FOUND"));
        repository.delete(e);
    }
    private Response toResponse(MotivoMovimiento e) { return new Response(e.getIdMotivoMovimiento(), e.getDescripcion()); }
}
