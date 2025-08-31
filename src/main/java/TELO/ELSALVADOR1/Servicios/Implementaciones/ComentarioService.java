package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Comentario;
import TELO.ELSALVADOR1.Repositorios.IComentarioRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IComentarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComentarioService implements IComentarioService {
    @Autowired
    private IComentarioRepository comentarioRepository;

    @Override
    public Page<Comentario> obtenerTodosPaginados(Pageable pageable) {
        return comentarioRepository.findAll(pageable);
    }

    @Override
    public List<Comentario> obtenerTodos() {

        return  comentarioRepository.findAll();
    }

    @Override
    public Comentario crearOEditar(Comentario comentario) {

        return comentarioRepository.save(comentario);
    }

    @Override
    public void eliminarPorId(Integer id) {
        comentarioRepository.deleteById(id);

    }

    @Override
    public Comentario obtenerPorId(Integer id) {
        Optional<Comentario> comentario = comentarioRepository.findById(id);
        return comentario.orElse(null);
    }
}
