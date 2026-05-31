package com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.time.LocalDateTime;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto.CategoriaProductoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto.CategoriaProductoDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.CategoriaProducto.CategoriaProductoDTO.ListItem;
@Service
public class CategoriaProductoServiceImpl implements CategoriaProductoService {
    private final CategoriaProductoRepository repository;
    public CategoriaProductoServiceImpl(CategoriaProductoRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findByFechaEliminadaIsNull().stream().map(e -> new ListItem(e.getIdCategoriaProducto(), e.getNombre(), e.getDescripcion(), e.getFechaCreada(), e.getEstado())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        CategoriaProducto e = repository.findByIdCategoriaProductoAndFechaEliminadaIsNull(id).orElseThrow(() -> new ApiException("CategoriaProducto no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        CategoriaProducto e = new CategoriaProducto();
        e.setNombre(request.nombre());
        e.setDescripcion(request.descripcion());
        e.setIdAsociado(request.idAsociado());
        e.setEstado(request.estado());
        e.setFechaCreada(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        CategoriaProducto e = repository.findByIdCategoriaProductoAndFechaEliminadaIsNull(id).orElseThrow(() -> new ApiException("CategoriaProducto no encontrado", "NOT_FOUND"));
        e.setNombre(request.nombre());
        e.setDescripcion(request.descripcion());
        e.setIdAsociado(request.idAsociado());
        e.setEstado(request.estado());
        e.setFechaModificada(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        CategoriaProducto e = repository.findByIdCategoriaProductoAndFechaEliminadaIsNull(id).orElseThrow(() -> new ApiException("CategoriaProducto no encontrado", "NOT_FOUND"));
        e.setFechaEliminada(LocalDateTime.now());
        repository.save(e);
    }
    private Response toResponse(CategoriaProducto e) { return new Response(e.getIdCategoriaProducto(), e.getNombre(), e.getDescripcion(), e.getIdAsociado(), e.getFechaCreada(), e.getFechaModificada(), e.getFechaEliminada(), e.getEstado(), e.getIdEmpleadoCreador(), e.getIdEmpleadoModificador(), e.getIdEmpleadoEliminador()); }
}
