package com.utp.sistemaclinicaveterinaria.modulos.MovimientoProducto;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.time.LocalDateTime;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.MovimientoProducto.MovimientoProductoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.MovimientoProducto.MovimientoProductoDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.MovimientoProducto.MovimientoProductoDTO.ListItem;
@Service
public class MovimientoProductoServiceImpl implements MovimientoProductoService {
    private final MovimientoProductoRepository repository;
    public MovimientoProductoServiceImpl(MovimientoProductoRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findByFechaEliminacionIsNull().stream().map(e -> new ListItem(e.getIdMovimiento(), e.getFechaCreacion())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        MovimientoProducto e = repository.findByIdMovimientoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("MovimientoProducto no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        MovimientoProducto e = new MovimientoProducto();
        e.setIdProducto(request.idProducto());
        e.setIdClaseMovimiento(request.idClaseMovimiento());
        e.setCantidad(request.cantidad());
        e.setStockAnterior(request.stockAnterior());
        e.setStockNuevo(request.stockNuevo());
        e.setIdMotivoMovimiento(request.idMotivoMovimiento());
        e.setIdAsociado(request.idAsociado());
        e.setFechaCreacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        MovimientoProducto e = repository.findByIdMovimientoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("MovimientoProducto no encontrado", "NOT_FOUND"));
        e.setIdProducto(request.idProducto());
        e.setIdClaseMovimiento(request.idClaseMovimiento());
        e.setCantidad(request.cantidad());
        e.setStockAnterior(request.stockAnterior());
        e.setStockNuevo(request.stockNuevo());
        e.setIdMotivoMovimiento(request.idMotivoMovimiento());
        e.setIdAsociado(request.idAsociado());
        e.setFechaModificacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        MovimientoProducto e = repository.findByIdMovimientoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("MovimientoProducto no encontrado", "NOT_FOUND"));
        e.setFechaEliminacion(LocalDateTime.now());
        repository.save(e);
    }
    private Response toResponse(MovimientoProducto e) { return new Response(e.getIdMovimiento(), e.getIdProducto(), e.getIdClaseMovimiento(), e.getCantidad(), e.getStockAnterior(), e.getStockNuevo(), e.getIdMotivoMovimiento(), e.getFechaCreacion(), e.getFechaModificacion(), e.getFechaEliminacion(), e.getIdAsociado(), e.getIdEmpleadoCreador(), e.getIdEmpleadoModificador(), e.getIdEmpleadoEliminador()); }
}
