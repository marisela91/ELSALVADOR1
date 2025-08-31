package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.ArchivoMensaje;
import TELO.ELSALVADOR1.Repositorios.IArchivoMensajeRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IArchivoMensajeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArchivoMensajeService implements IArchivoMensajeService {
    @Autowired
    private IArchivoMensajeRepository archivoMensajeRepository;
    @Override
    public Page<ArchivoMensaje> obtenerTodosPaginados(Pageable pageable) {
        return archivoMensajeRepository.findAll(pageable);
    }

    @Override
    public List<ArchivoMensaje> obtenerTodos() {

        return archivoMensajeRepository.findAll();
    }

    @Override
    public ArchivoMensaje crearOEditar(ArchivoMensaje archivoMensaje) {

        return archivoMensajeRepository.save(archivoMensaje);
    }

    @Override
    public void eliminarPorId(Integer id) {
        archivoMensajeRepository.deleteById(id);

    }

    @Override
    public ArchivoMensaje obtenerPorId(Integer id) {
        Optional<ArchivoMensaje> archivoMensaje = archivoMensajeRepository.findById(id);
        return archivoMensaje.orElse(null);
    }
}
