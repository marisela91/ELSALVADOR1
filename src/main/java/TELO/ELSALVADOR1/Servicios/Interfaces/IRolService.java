package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Rol;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IRolService {
    Page<Rol> obtenerTodosPaginados(Pageable pageable);
    List<Rol> obtenerTodos();
    Rol crearOEditar(Rol rol);
    void eliminarPorId(Integer id);
    Rol obtenerPorId(Integer id);
}
