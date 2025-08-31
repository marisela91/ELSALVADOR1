package TELO.ELSALVADOR1.Servicios.Interfaces;
import TELO.ELSALVADOR1.Modelos.UsuarioRol;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IUsuarioRolService {
    Page<UsuarioRol> obtenerTodosPaginados(Pageable pageable);
    List<UsuarioRol> obtenerTodos();
    UsuarioRol crearOEditar(UsuarioRol usuarioRol);
    void eliminarPorId(Integer id);
    UsuarioRol obtenerPorId(Integer id);
}
