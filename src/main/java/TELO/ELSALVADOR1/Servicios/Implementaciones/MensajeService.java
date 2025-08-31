package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Mensaje;
import TELO.ELSALVADOR1.Repositorios.IMensajeRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IMensajeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MensajeService implements IMensajeService {
    @Autowired
    private IMensajeRepository mensajeRepository;
    @Override
    public Page<Mensaje> obtenerTodosPaginados(Pageable pageable) {
        return mensajeRepository.findAll(pageable);
    }

    @Override
    public List<Mensaje> obtenerTodos() {

        return mensajeRepository.findAll();
    }

    @Override
    public Mensaje crearOEditar(Mensaje mensaje) {

        return mensajeRepository.save(mensaje);
    }

    @Override
    public void eliminarPorId(Integer id) {
        mensajeRepository.deleteById(id);

    }

    @Override
    public Mensaje obtenerPorId(Integer id) {

        Optional<Mensaje> mensaje = mensajeRepository.findById(id);
        return mensaje.orElse(null);
    }
}
