package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.ArchivoMensaje;
import TELO.ELSALVADOR1.Modelos.Chat;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IArchivoMensajeService {
    Page<ArchivoMensaje> obtenerTodosPaginados(Pageable pageable);

    List<ArchivoMensaje> obtenerTodos();
ArchivoMensaje crearOEditar( ArchivoMensaje archivoMensaje);
    void eliminarPorId(Integer id);
    ArchivoMensaje obtenerPorId(Integer id);

}
