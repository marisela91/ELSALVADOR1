package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Usuario;
import TELO.ELSALVADOR1.Modelos.UsuarioRol;
import TELO.ELSALVADOR1.Repositorios.IUsuarioRolRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IUsuarioRolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class UsuarioRolService implements IUsuarioRolService {
    @Autowired
    private IUsuarioRolRepository usuarioRolRepository;

    @Override
    public Page<UsuarioRol> obtenerTodosPaginados(Pageable pageable) {
        return usuarioRolRepository.findAll(pageable);
    }

    @Override
    public List<UsuarioRol> obtenerTodos() {

        return usuarioRolRepository.findAll();
    }

    @Override
    public UsuarioRol crearOEditar(UsuarioRol usuarioRol) {
        return usuarioRolRepository.save(usuarioRol);
    }

    @Override
    public void eliminarPorId(Integer id) {
   usuarioRolRepository.deleteById(id);
    }

    @Override
    public UsuarioRol obtenerPorId(Integer id) {
        Optional<UsuarioRol> usuarioRol = usuarioRolRepository.findById(id);

        return usuarioRol.orElse(null);
    }
}
