package TELO.ELSALVADOR1.Repositorios;
import TELO.ELSALVADOR1.Modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {

}
