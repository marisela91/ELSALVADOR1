package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IClienteService {
    Page<Cliente> obtenerTodosPaginados(Pageable pageable);
    List<Cliente> obtenerTodos();
    Cliente crearOEditar( Cliente cliente);
    void eliminarPorId(Integer id);
    Cliente obtenerPorId(Integer id);

}
