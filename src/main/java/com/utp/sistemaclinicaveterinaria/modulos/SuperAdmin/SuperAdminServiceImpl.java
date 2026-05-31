package com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin;
import org.springframework.stereotype.Service;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
import java.time.LocalDateTime;
import java.util.List;
import com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin.SuperAdminDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin.SuperAdminDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.SuperAdmin.SuperAdminDTO.ListItem;
@Service
public class SuperAdminServiceImpl implements SuperAdminService {
    private final SuperAdminRepository repository;
    public SuperAdminServiceImpl(SuperAdminRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findByFechaEliminacionIsNull().stream().map(e -> new ListItem(e.getIdSuper(), e.getCorreo(), e.getContrasena(), e.getFechaCreacion(), e.getEstado())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        SuperAdmin e = repository.findByIdSuperAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("SuperAdmin no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        SuperAdmin e = new SuperAdmin();
        e.setCorreo(request.correo());
        e.setContrasena(request.contrasena());
        e.setEstado(request.estado());
        e.setFechaCreacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        SuperAdmin e = repository.findByIdSuperAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("SuperAdmin no encontrado", "NOT_FOUND"));
        e.setCorreo(request.correo());
        e.setContrasena(request.contrasena());
        e.setEstado(request.estado());
        e.setFechaModificacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        SuperAdmin e = repository.findByIdSuperAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("SuperAdmin no encontrado", "NOT_FOUND"));
        e.setFechaEliminacion(LocalDateTime.now());
        repository.save(e);
    }
    private Response toResponse(SuperAdmin e) { return new Response(e.getIdSuper(), e.getCorreo(), e.getContrasena(), e.getFechaCreacion(), e.getEstado(), e.getFechaModificacion(), e.getFechaEliminacion()); }
}
