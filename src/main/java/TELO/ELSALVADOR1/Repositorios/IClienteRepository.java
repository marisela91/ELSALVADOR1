package TELO.ELSALVADOR1.Repositorios;

import TELO.ELSALVADOR1.Modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClienteRepository extends JpaRepository<Cliente, Integer> {
}
