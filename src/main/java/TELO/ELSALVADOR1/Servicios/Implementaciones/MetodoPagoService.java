package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.MetodoPago;
import TELO.ELSALVADOR1.Repositorios.IMetodoPagoRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IMetodoPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MetodoPagoService implements IMetodoPagoService {
    @Autowired
    private IMetodoPagoRepository metodoPagoRepository;
    @Override
    public Page<MetodoPago> obtenerTodosPaginados(Pageable pageable) {
        return metodoPagoRepository.findAll(pageable);
    }

    @Override
    public List<MetodoPago> obtenerTodos() {
        return metodoPagoRepository.findAll();
    }

    @Override
    public MetodoPago crearOEditar(MetodoPago metodopago) {

        return metodoPagoRepository.save(metodopago);
    }

    @Override
    public void eliminarPorId(Integer id) {
metodoPagoRepository.deleteById(id);
    }

    @Override
    public MetodoPago obtenerPorId(Integer id) {

        Optional<MetodoPago> metodoPago = metodoPagoRepository.findById(id);
        return metodoPago.orElse(null);
    }
}
