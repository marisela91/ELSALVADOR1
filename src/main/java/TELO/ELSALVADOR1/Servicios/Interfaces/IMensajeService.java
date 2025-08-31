package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Mensaje;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IMensajeService {

    Page<Mensaje> obtenerTodosPaginados(Pageable pageable);
    List<Mensaje> obtenerTodos();
     Mensaje crearOEditar(Mensaje mensaje);
    void eliminarPorId(Integer id);
    Mensaje obtenerPorId(Integer id);
}
