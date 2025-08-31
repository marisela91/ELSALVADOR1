package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "Reserva")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reservaID;

    @ManyToOne
    @JoinColumn(name = "ClienteID", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "ProfessionalID", nullable = false)
    private Profesional professional;

    @ManyToOne
    @JoinColumn(name = "ServicioID", nullable = false)
    private Servicio servicio;

    @NotNull
    private LocalDateTime fechaReserva;

    @Column(nullable = false, length = 50)
    private String status;

    // Getters y setters...
}
