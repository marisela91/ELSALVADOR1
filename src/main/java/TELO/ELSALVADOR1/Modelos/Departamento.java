package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "Departamento")
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer departamentoID;

    @NotBlank(message = "El nombre del departamento es obligatorio")
    @Column(nullable = false, unique = true, length = 100)
    private String departamentoNombre;

    public Integer getDepartamentoID() {
        return departamentoID;
    }

    public void setDepartamentoID(Integer departamentoID) {
        this.departamentoID = departamentoID;
    }

    // Getters y setters...
}
