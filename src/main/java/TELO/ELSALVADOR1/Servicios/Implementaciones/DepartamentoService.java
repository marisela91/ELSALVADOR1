package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Departamento;
import TELO.ELSALVADOR1.Repositorios.IDepartamentoRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IDepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService implements IDepartamentoService {
    @Autowired
    private IDepartamentoRepository departamentoRepository;
    @Override
    public Page<Departamento> obtenerTodosPaginados(Pageable pageable) {
        return departamentoRepository.findAll(pageable);
    }

    @Override
    public List<Departamento> obtenerTodos() {

        return departamentoRepository.findAll();
    }

    @Override
    public Departamento crearOEditar(Departamento departamento) {

        return departamentoRepository.save(departamento);
    }

    @Override
    public void eliminarPorId(Integer id) {
        departamentoRepository.deleteById(id);

    }

    @Override
    public Departamento obtenerPorId(Integer id) {
        Optional<Departamento> departamento = departamentoRepository.findById(id);
        return departamento.orElse(null);
    }
}
