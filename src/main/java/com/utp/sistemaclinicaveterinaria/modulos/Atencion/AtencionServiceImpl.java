package com.utp.sistemaclinicaveterinaria.modulos.Atencion;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.utp.sistemaclinicaveterinaria.modulos.Atencion.AtencionDTO.ListItem;
import com.utp.sistemaclinicaveterinaria.modulos.Atencion.AtencionDTO.Request;
import com.utp.sistemaclinicaveterinaria.modulos.Atencion.AtencionDTO.Response;
import com.utp.sistemaclinicaveterinaria.modulos.common.ApiException;
@Service
public class AtencionServiceImpl implements AtencionService {
    private final AtencionRepository repository;
    public AtencionServiceImpl(AtencionRepository repository) { this.repository = repository; }
    @Override public List<ListItem> listar() { return repository.findByFechaEliminacionIsNull().stream().map(e -> new ListItem(e.getIdAtencion(), e.getObservacion(), e.getFechaCreacion())).toList(); }
    @Override public Response obtenerPorId(Integer id) {
        Atencion e = repository.findByIdAtencionAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Atencion no encontrado", "NOT_FOUND"));
        return toResponse(e);
    }
    @Override public Response crear(Request request) {
        Atencion e = new Atencion();
        e.setIdCitaProgramada(request.idCitaProgramada());
        e.setIdTriaje(request.idTriaje());
        e.setIdAsociado(request.idAsociado());
        e.setFechaAtencion(request.fechaAtencion());
        e.setHoraInicio(request.horaInicio());
        e.setHoraFin(request.horaFin());
        e.setObservacion(request.observacion());
        e.setIdEstadoSalida(request.idEstadoSalida());
        e.setIdEstadoAtencion(request.idEstadoAtencion());
        e.setIdMascota(request.idMascota());
        e.setFechaCreacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public Response actualizar(Integer id, Request request) {
        Atencion e = repository.findByIdAtencionAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Atencion no encontrado", "NOT_FOUND"));
        e.setIdCitaProgramada(request.idCitaProgramada());
        e.setIdTriaje(request.idTriaje());
        e.setIdAsociado(request.idAsociado());
        e.setFechaAtencion(request.fechaAtencion());
        e.setHoraInicio(request.horaInicio());
        e.setHoraFin(request.horaFin());
        e.setObservacion(request.observacion());
        e.setIdEstadoSalida(request.idEstadoSalida());
        e.setIdEstadoAtencion(request.idEstadoAtencion());
        e.setIdMascota(request.idMascota());
        e.setFechaModificacion(LocalDateTime.now());
        e = repository.save(e);
        return toResponse(e);
    }
    @Override public void eliminar(Integer id) {
        Atencion e = repository.findByIdAtencionAndFechaEliminacionIsNull(id).orElseThrow(() -> new ApiException("Atencion no encontrado", "NOT_FOUND"));
        e.setFechaEliminacion(LocalDateTime.now());
        repository.save(e);
    }
    private Response toResponse(Atencion e) { return new Response(e.getIdAtencion(), e.getIdCitaProgramada(), e.getIdTriaje(), e.getIdAsociado(), e.getFechaAtencion(), e.getHoraInicio(), e.getHoraFin(), e.getObservacion(), e.getIdEstadoSalida(), e.getFechaCreacion(), e.getFechaModificacion(), e.getFechaEliminacion(), e.getIdEstadoAtencion(), e.getIdMascota(), e.getIdEmpleadoCreador(), e.getIdEmpleadoModificador(), e.getIdEmpleadoEliminador()); }
}
