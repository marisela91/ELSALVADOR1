package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "Servicio")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer servicioID;

    @NotBlank(message = "El nombre del servicio es obligatorio")
    @Column(nullable = false, unique = true, length = 100)
    private String nombreServicio;

    @NotBlank(message = "La descripción es obligatoria")
    @Column(nullable = false, length = 500)
    private String descripcion;

    // Getters y setters...
}
