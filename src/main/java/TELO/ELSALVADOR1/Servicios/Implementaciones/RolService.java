package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Rol;
import TELO.ELSALVADOR1.Modelos.Usuario;
import TELO.ELSALVADOR1.Repositorios.IRolRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IRolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolService implements IRolService {
    @Autowired
    private IRolRepository rolRepository;

    @Override
    public Page<Rol> obtenerTodosPaginados(Pageable pageable) {
        return rolRepository.findAll(pageable);
    }

    @Override
    public List<Rol> obtenerTodos() {

        return rolRepository.findAll();
    }

    @Override
    public Rol crearOEditar(Rol rol) {

        return rolRepository.save(rol);
    }

    @Override
    public void eliminarPorId(Integer id) {
        rolRepository.deleteById(id);

    }

    @Override
    public Rol obtenerPorId(Integer id) {
        Optional<Rol> rol = rolRepository.findById(id);

        return rol.orElse(null);
    }
}
