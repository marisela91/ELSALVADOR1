package TELO.ELSALVADOR1.Repositorios;
import TELO.ELSALVADOR1.Modelos.Chat;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IChatRepository extends JpaRepository<Chat, Integer> {
}
