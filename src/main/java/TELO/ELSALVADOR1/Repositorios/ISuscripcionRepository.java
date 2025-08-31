package TELO.ELSALVADOR1.Repositorios;
import TELO.ELSALVADOR1.Modelos.Suscripcion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface ISuscripcionRepository extends JpaRepository <Suscripcion, Integer> {}
