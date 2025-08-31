package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Servicio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IServicioService {
    Page<Servicio> obtenerTodosPaginados(Pageable pageable);
    List<Servicio> obtenerTodos();
    Servicio crearOEditar(Servicio servicio);
    void eliminarPorId(Integer id);
    Servicio obtenerPorId(Integer id);
}