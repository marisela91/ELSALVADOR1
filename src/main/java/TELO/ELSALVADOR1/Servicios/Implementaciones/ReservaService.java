package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Reserva;
import TELO.ELSALVADOR1.Repositorios.IReservaRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService implements IReservaService {

    @Autowired
    private IReservaRepository reservaRepository;
    @Override
    public Page<Reserva> obtenerTodosPaginados(Pageable pageable) {
        return reservaRepository.findAll(pageable);
    }

    @Override
    public List<Reserva> obtenerTodos() {

        return reservaRepository.findAll();
    }

    @Override
    public Reserva crearOEditar(Reserva reserva) {

        return reservaRepository.save(reserva);
    }

    @Override
    public void eliminarPorId(Integer id) {
   reservaRepository.deleteById(id);
    }

    @Override
    public Reserva obtenerPorId(Integer id) {
        Optional<Reserva> reserva = reservaRepository.findById(id);

        return reserva.orElse(null);
    }
}
