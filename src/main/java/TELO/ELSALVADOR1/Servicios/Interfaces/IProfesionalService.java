package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Profesional;
import TELO.ELSALVADOR1.Modelos.Reserva;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IProfesionalService {

    Page<Profesional> obtenerTodosPaginados(Pageable pageable);
    List<Profesional> obtenerTodos();
    Profesional crearOEditar(Profesional profesional);
    void eliminarPorId(Integer id);
    Profesional obtenerPorId(Integer id);
}
