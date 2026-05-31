package com.utp.sistemaclinicaveterinaria.modulos.MetodoPago;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.MetodoPago.MetodoPagoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.MetodoPago.MetodoPagoDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.MetodoPago.MetodoPagoDTO.ListItem;
@Service
public class MetodoPagoServiceImpl implements MetodoPagoService {
    private final MetodoPagoRepository repository;
    public MetodoPagoServiceImpl(MetodoPagoRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findAll().stream().map(e -> new ListItem(e.getIdMetodoPago(), e.getNombre(), e.getDescripcion(), e.getEstado())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        MetodoPago e = repository.findById(id).orElseThrow(() -> new ApiException("MetodoPago no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        MetodoPago e = new MetodoPago();
        e.setNombre(request.nombre());
        e.setDescripcion(request.descripcion());
        e.setEstado(request.estado());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        MetodoPago e = repository.findById(id).orElseThrow(() -> new ApiException("MetodoPago no encontrado", "NOT_FOUND"));
        e.setNombre(request.nombre());
        e.setDescripcion(request.descripcion());
        e.setEstado(request.estado());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        MetodoPago e = repository.findById(id).orElseThrow(() -> new ApiException("MetodoPago no encontrado", "NOT_FOUND"));
        repository.delete(e);
    }
    private Response toResponse(MetodoPago e) { return new Response(e.getIdMetodoPago(), e.getNombre(), e.getDescripcion(), e.getEstado()); }
}
