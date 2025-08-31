package TELO.ELSALVADOR1.Repositorios;

import TELO.ELSALVADOR1.Modelos.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IComentarioRepository extends JpaRepository<Comentario, Integer> {
}
