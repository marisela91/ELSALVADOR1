package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IUsuarioService {
    Page<Usuario> obtenerTodosPaginados(Pageable pageable);
    List<Usuario> obtenerTodos();
    Usuario crearOEditar(Usuario usuario);
    void eliminarPorId(Integer id);
    Usuario obtenerPorId(Integer id);
}
