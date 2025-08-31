package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Pago;
import TELO.ELSALVADOR1.Modelos.Profesional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IPagoService {
    Page<Pago> obtenerTodosPaginados(Pageable pageable);
    List<Pago> obtenerTodos();
    Pago crearOEditar(Pago pago);
    void eliminarPorId(Integer id);
    Pago obtenerPorId(Integer id);

}
