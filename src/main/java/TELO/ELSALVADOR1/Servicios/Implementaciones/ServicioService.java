package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Servicio;
import TELO.ELSALVADOR1.Modelos.Usuario;
import TELO.ELSALVADOR1.Repositorios.IServicioRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioService implements IServicioService {
    @Autowired
    private IServicioRepository servicioRepository;
    @Override
    public Page<Servicio> obtenerTodosPaginados(Pageable pageable) {
        return servicioRepository.findAll(pageable);
    }

    @Override
    public List<Servicio> obtenerTodos()
    {
        return servicioRepository.findAll();
    }

    @Override
    public Servicio crearOEditar(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    @Override
    public void eliminarPorId(Integer id) {
        servicioRepository.deleteById(id);

    }

    @Override
    public Servicio obtenerPorId(Integer id) {
        Optional<Servicio> servicio = servicioRepository.findById(id);

        return servicio.orElse(null);
    }
}
