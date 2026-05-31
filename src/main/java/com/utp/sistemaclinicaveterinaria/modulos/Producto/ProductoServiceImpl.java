package com.utp.sistemaclinicaveterinaria.modulos.Producto;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.time.LocalDateTime;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.Producto.ProductoDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.Producto.ProductoDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.Producto.ProductoDTO.ListItem;
@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository repository;
    public ProductoServiceImpl(ProductoRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findByFechaEliminacionIsNull().stream().map(e -> new ListItem(e.getIdProducto(), e.getNombre(), e.getLote(), e.getConcentracion(), e.getFechaCreacion(), e.getEstado())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        Producto e = repository.findByIdProductoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Producto no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        Producto e = new Producto();
        e.setNombre(request.nombre());
        e.setIdCategoria(request.idCategoria());
        e.setFechaFabricacion(request.fechaFabricacion());
        e.setFechaVencimiento(request.fechaVencimiento());
        e.setLote(request.lote());
        e.setEstado(request.estado());
        e.setCantidadIngreso(request.cantidadIngreso());
        e.setPrecioCompra(request.precioCompra());
        e.setConcentracion(request.concentracion());
        e.setPrecioVenta(request.precioVenta());
        e.setRequiereReceta(request.requiereReceta());
        e.setProveedor(request.proveedor());
        e.setIdPresentacion(request.idPresentacion());
        e.setCantidadMinima(request.cantidadMinima());
        e.setIdEmpleadoAsociado(request.idEmpleadoAsociado());
        e.setRequiereInventario(request.requiereInventario());
        e.setNotas(request.notas());
        e.setFechaCreacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        Producto e = repository.findByIdProductoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Producto no encontrado", "NOT_FOUND"));
        e.setNombre(request.nombre());
        e.setIdCategoria(request.idCategoria());
        e.setFechaFabricacion(request.fechaFabricacion());
        e.setFechaVencimiento(request.fechaVencimiento());
        e.setLote(request.lote());
        e.setEstado(request.estado());
        e.setCantidadIngreso(request.cantidadIngreso());
        e.setPrecioCompra(request.precioCompra());
        e.setConcentracion(request.concentracion());
        e.setPrecioVenta(request.precioVenta());
        e.setRequiereReceta(request.requiereReceta());
        e.setProveedor(request.proveedor());
        e.setIdPresentacion(request.idPresentacion());
        e.setCantidadMinima(request.cantidadMinima());
        e.setIdEmpleadoAsociado(request.idEmpleadoAsociado());
        e.setRequiereInventario(request.requiereInventario());
        e.setNotas(request.notas());
        e.setFechaModificacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        Producto e = repository.findByIdProductoAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Producto no encontrado", "NOT_FOUND"));
        e.setFechaEliminacion(LocalDateTime.now());
        repository.save(e);
    }
    private Response toResponse(Producto e) { return new Response(e.getIdProducto(), e.getNombre(), e.getIdCategoria(), e.getFechaFabricacion(), e.getFechaVencimiento(), e.getLote(), e.getFechaCreacion(), e.getFechaModificacion(), e.getFechaEliminacion(), e.getEstado(), e.getCantidadIngreso(), e.getPrecioCompra(), e.getConcentracion(), e.getPrecioVenta(), e.getRequiereReceta(), e.getProveedor(), e.getIdPresentacion(), e.getCantidadMinima(), e.getIdEmpleadoAsociado(), e.getRequiereInventario(), e.getNotas(), e.getIdEmpleadoCreador(), e.getIdEmpleadoModificador(), e.getIdEmpleadoEliminador()); }
}
