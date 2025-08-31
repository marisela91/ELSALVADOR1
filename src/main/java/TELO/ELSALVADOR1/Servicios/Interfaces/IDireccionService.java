package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Direccion;
import TELO.ELSALVADOR1.Modelos.Mensaje;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IDireccionService {
    Page<Direccion> obtenerTodosPaginados(Pageable pageable);
    List<Direccion> obtenerTodos();
    Direccion crearOEditar(Direccion direccion);
    void eliminarPorId(Integer id);
    Direccion obtenerPorId(Integer id);
}
