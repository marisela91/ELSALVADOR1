package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Notificacion;
import TELO.ELSALVADOR1.Modelos.Pago;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface INotificacionService {
    Page<Notificacion> obtenerTodosPaginados(Pageable pageable);
    List<Notificacion> obtenerTodos();
    Notificacion crearOEditar(Notificacion notificacion);
    void eliminarPorId(Integer id);
    Notificacion obtenerPorId(Integer id);

}
