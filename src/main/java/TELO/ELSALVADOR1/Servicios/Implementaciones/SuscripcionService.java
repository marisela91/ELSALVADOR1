package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Suscripcion;
import TELO.ELSALVADOR1.Repositorios.IServicioRepository;
import TELO.ELSALVADOR1.Repositorios.ISuscripcionRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.ISuscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class SuscripcionService implements ISuscripcionService {

    @Autowired
    private ISuscripcionRepository suscripcionRepository;

    @Override
    public Page<Suscripcion> obtenerTodosPaginados(Pageable pageable) {
        return suscripcionRepository.findAll(pageable);
    }

    @Override
    public List<Suscripcion> obtenerTodos() {

        return suscripcionRepository.findAll();
    }

    @Override
    public Suscripcion crearOEditar(Suscripcion suscripcion) {

        return suscripcionRepository.save(suscripcion);
    }

    @Override
    public void eliminarPorId(Integer id) {
        suscripcionRepository.deleteById(id);

    }

    @Override
    public Suscripcion obtenerPorId(Integer id) {

        Optional<Suscripcion> suscripcion = suscripcionRepository.findById(id);
        return suscripcion.orElse(null);
    }
}
