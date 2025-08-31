package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Notificacion;
import TELO.ELSALVADOR1.Repositorios.INotificacionRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.INotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificacionService implements INotificacionService {

    @Autowired
    private INotificacionRepository notificacionRepository;
    @Override
    public Page<Notificacion> obtenerTodosPaginados(Pageable pageable) {
        return notificacionRepository.findAll(pageable);
    }

    @Override
    public List<Notificacion> obtenerTodos() {

        return notificacionRepository.findAll();
    }

    @Override
    public Notificacion crearOEditar(Notificacion notificacion) {

        return notificacionRepository.save(notificacion);
    }

    @Override
    public void eliminarPorId(Integer id) {
          notificacionRepository.deleteById(id);
    }

    @Override
    public Notificacion obtenerPorId(Integer id) {
        Optional<Notificacion> notificacion = notificacionRepository.findById(id);
        return notificacion.orElse(null);
    }
}
