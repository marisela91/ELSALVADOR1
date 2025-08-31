package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Reserva;
import TELO.ELSALVADOR1.Modelos.Rol;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IReservaService {
    Page<Reserva> obtenerTodosPaginados(Pageable pageable);
    List<Reserva> obtenerTodos();
    Reserva crearOEditar(Reserva reserva);
    void eliminarPorId(Integer id);
    Reserva obtenerPorId(Integer id);
}
