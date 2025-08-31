package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Chat;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IChatService {
    Page<Chat> obtenerTodosPaginados(Pageable pageable);
    List<Chat> obtenerTodos();
    Chat crearOEditar( Chat chat);
    void eliminarPorId(Integer id);
    Chat obtenerPorId(Integer id);


}
