package TELO.ELSALVADOR1.Servicios.Interfaces;

import TELO.ELSALVADOR1.Modelos.Departamento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IDepartamentoService {
    Page<Departamento> obtenerTodosPaginados(Pageable pageable);
    List<Departamento> obtenerTodos();
    Departamento crearOEditar(Departamento departamento);
    void eliminarPorId(Integer id);
    Departamento obtenerPorId(Integer id);

}
