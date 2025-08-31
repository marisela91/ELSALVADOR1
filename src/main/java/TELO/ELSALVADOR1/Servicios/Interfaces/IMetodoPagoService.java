package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.MetodoPago;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IMetodoPagoService {

    Page<MetodoPago> obtenerTodosPaginados(Pageable pageable);
    List<MetodoPago> obtenerTodos();
    MetodoPago crearOEditar(MetodoPago metodopago);
    void eliminarPorId(Integer id);
    MetodoPago obtenerPorId(Integer id);
}
