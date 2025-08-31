package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Suscripcion")
public class Suscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer suscripcionID;

    @ManyToOne
    @JoinColumn(name = "ProfessionalID", nullable = false)
    private Profesional professional;

    @Column(nullable = false, length = 50)
    private String tipoSuscripcion;

    @ManyToOne
    @JoinColumn(name = "MetodoPagoID", nullable = false)
    private MetodoPago metodoPago;

    @DecimalMin(value = "0.00", message = "El monto debe ser positivo")
    @Column(nullable = false)
    private BigDecimal monto;

    @Column(nullable = false)
    private LocalDateTime fechaInicio = LocalDateTime.now();

    private LocalDateTime fechaFin;

    // Getters y setters...
}
