package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Pago;
import TELO.ELSALVADOR1.Repositorios.IPagoRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PagoService implements IPagoService {

    @Autowired
    private IPagoRepository pagoRepository;
    @Override
    public Page<Pago> obtenerTodosPaginados(Pageable pageable) {
        return pagoRepository.findAll(pageable);
    }

    @Override
    public List<Pago> obtenerTodos() {
        return pagoRepository.findAll();
    }

    @Override
    public Pago crearOEditar(Pago pago) {

        return pagoRepository.save(pago);
    }

    @Override
    public void eliminarPorId(Integer id) {
        pagoRepository.deleteById(id);

    }

    @Override
    public Pago obtenerPorId(Integer id) {
        Optional<Pago> pago = pagoRepository.findById(id);
        return pago.orElse(null);
    }
}
