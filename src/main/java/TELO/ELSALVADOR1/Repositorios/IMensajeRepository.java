package TELO.ELSALVADOR1.Repositorios;

import TELO.ELSALVADOR1.Modelos.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMensajeRepository extends JpaRepository<Mensaje, Integer> {
}
