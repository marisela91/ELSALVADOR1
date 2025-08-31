package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Profesional;
import TELO.ELSALVADOR1.Repositorios.IProfesionalRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IProfesionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class ProfesionalService implements IProfesionalService {

    @Autowired
    private IProfesionalRepository profesionalRepository;
    @Override
    public Page<Profesional> obtenerTodosPaginados(Pageable pageable) {
        return profesionalRepository.findAll(pageable);
    }

    @Override
    public List<Profesional> obtenerTodos() {

        return profesionalRepository.findAll();
    }

    @Override
    public Profesional crearOEditar(Profesional profesional) {

        return profesionalRepository.save(profesional);
    }

    @Override
    public void eliminarPorId(Integer id) {
        profesionalRepository.deleteById(id);

    }

    @Override
    public Profesional obtenerPorId(Integer id) {
        Optional<Profesional> profesional = profesionalRepository.findById(id);
        return profesional.orElse(null);
    }
}
