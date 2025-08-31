package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Direccion;
import TELO.ELSALVADOR1.Repositorios.IDireccionRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IDireccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DireccionService implements IDireccionService {

    @Autowired
    private IDireccionRepository direccionRepository;
    @Override
    public Page<Direccion> obtenerTodosPaginados(Pageable pageable) {
        return direccionRepository.findAll(pageable);
    }

    @Override
    public List<Direccion> obtenerTodos() {

        return direccionRepository.findAll();
    }

    @Override
    public Direccion crearOEditar(Direccion direccion) {
        return direccionRepository.save(direccion);
    }

    @Override
    public void eliminarPorId(Integer id) {
     direccionRepository.deleteById(id);
    }

    @Override
    public Direccion obtenerPorId(Integer id) {
        Optional<Direccion> direccion = direccionRepository.findById(id);
                return direccion.orElse(null);
    }
}
