package com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.time.LocalDateTime;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle.VentaDetalleDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle.VentaDetalleDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.VentaDetalle.VentaDetalleDTO.ListItem;
@Service
public class VentaDetalleServiceImpl implements VentaDetalleService {
    private final VentaDetalleRepository repository;
    public VentaDetalleServiceImpl(VentaDetalleRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findByFechaEliminacionIsNull().stream().map(e -> new ListItem(e.getIdVentaDetalle(), e.getFechaCreacion())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        VentaDetalle e = repository.findByIdVentaDetalleAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("VentaDetalle no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        VentaDetalle e = new VentaDetalle();
        e.setIdVenta(request.idVenta());
        e.setIdProducto(request.idProducto());
        e.setIdServicio(request.idServicio());
        e.setCantidad(request.cantidad());
        e.setPrecioUnitario(request.precioUnitario());
        e.setSubtotal(request.subtotal());
        e.setFechaCreacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        VentaDetalle e = repository.findByIdVentaDetalleAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("VentaDetalle no encontrado", "NOT_FOUND"));
        e.setIdVenta(request.idVenta());
        e.setIdProducto(request.idProducto());
        e.setIdServicio(request.idServicio());
        e.setCantidad(request.cantidad());
        e.setPrecioUnitario(request.precioUnitario());
        e.setSubtotal(request.subtotal());
        e.setFechaModificacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        VentaDetalle e = repository.findByIdVentaDetalleAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("VentaDetalle no encontrado", "NOT_FOUND"));
        e.setFechaEliminacion(LocalDateTime.now());
        repository.save(e);
    }
    private Response toResponse(VentaDetalle e) { return new Response(e.getIdVentaDetalle(), e.getIdVenta(), e.getIdProducto(), e.getIdServicio(), e.getCantidad(), e.getPrecioUnitario(), e.getSubtotal(), e.getFechaCreacion(), e.getFechaModificacion(), e.getFechaEliminacion(), e.getIdEmpleadoCreador(), e.getIdEmpleadoModificador(), e.getIdEmpleadoEliminador()); }
}
