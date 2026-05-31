package com.utp.sistemaclinicaveterinaria.modulos.Venta;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.time.LocalDateTime;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.Venta.VentaDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.Venta.VentaDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.Venta.VentaDTO.ListItem;
@Service
public class VentaServiceImpl implements VentaService {
    private final VentaRepository repository;
    public VentaServiceImpl(VentaRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findByFechaEliminacionIsNull().stream().map(e -> new ListItem(e.getIdVenta(), e.getCodigoVenta(), e.getTipoComprobante(), e.getDniComprador(), e.getFechaCreacion())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        Venta e = repository.findByIdVentaAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Venta no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        Venta e = new Venta();
        e.setCodigoVenta(request.codigoVenta());
        e.setIdAtencion(request.idAtencion());
        e.setIdCita(request.idCita());
        e.setIdDueno(request.idDueno());
        e.setTipoComprobante(request.tipoComprobante());
        e.setFechaVenta(request.fechaVenta());
        e.setSubTotal(request.subTotal());
        e.setDescuento(request.descuento());
        e.setIgv(request.igv());
        e.setTotal(request.total());
        e.setMontoPagado(request.montoPagado());
        e.setEstadoVenta(request.estadoVenta());
        e.setIdMetodoPago(request.idMetodoPago());
        e.setIdEmpleadoAsociado(request.idEmpleadoAsociado());
        e.setDniComprador(request.dniComprador());
        e.setNombreComprador(request.nombreComprador());
        e.setFechaCreacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        Venta e = repository.findByIdVentaAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Venta no encontrado", "NOT_FOUND"));
        e.setCodigoVenta(request.codigoVenta());
        e.setIdAtencion(request.idAtencion());
        e.setIdCita(request.idCita());
        e.setIdDueno(request.idDueno());
        e.setTipoComprobante(request.tipoComprobante());
        e.setFechaVenta(request.fechaVenta());
        e.setSubTotal(request.subTotal());
        e.setDescuento(request.descuento());
        e.setIgv(request.igv());
        e.setTotal(request.total());
        e.setMontoPagado(request.montoPagado());
        e.setEstadoVenta(request.estadoVenta());
        e.setIdMetodoPago(request.idMetodoPago());
        e.setIdEmpleadoAsociado(request.idEmpleadoAsociado());
        e.setDniComprador(request.dniComprador());
        e.setNombreComprador(request.nombreComprador());
        e.setFechaModificacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        Venta e = repository.findByIdVentaAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Venta no encontrado", "NOT_FOUND"));
        e.setFechaEliminacion(LocalDateTime.now());
        repository.save(e);
    }
    private Response toResponse(Venta e) { return new Response(e.getIdVenta(), e.getCodigoVenta(), e.getIdAtencion(), e.getIdCita(), e.getIdDueno(), e.getTipoComprobante(), e.getFechaVenta(), e.getSubTotal(), e.getDescuento(), e.getIgv(), e.getTotal(), e.getMontoPagado(), e.getEstadoVenta(), e.getIdMetodoPago(), e.getIdEmpleadoAsociado(), e.getFechaCreacion(), e.getFechaModificacion(), e.getFechaEliminacion(), e.getIdEmpleadoCreador(), e.getIdEmpleadoModificador(), e.getIdEmpleadoEliminador(), e.getDniComprador(), e.getNombreComprador()); }
}
