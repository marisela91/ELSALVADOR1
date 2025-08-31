package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Comentario;
import TELO.ELSALVADOR1.Modelos.Departamento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IComentarioService {
    Page<Comentario> obtenerTodosPaginados(Pageable pageable);
    List<Comentario> obtenerTodos();
    Comentario crearOEditar( Comentario comentario);
    void eliminarPorId(Integer id);
    Comentario obtenerPorId(Integer id);


}
