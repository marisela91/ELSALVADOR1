package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Suscripcion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ISuscripcionService {
    Page<Suscripcion> obtenerTodosPaginados(Pageable pageable);
    List<Suscripcion> obtenerTodos();
    Suscripcion crearOEditar(Suscripcion suscripcion);
    void eliminarPorId(Integer id);
    Suscripcion obtenerPorId(Integer id);
}
