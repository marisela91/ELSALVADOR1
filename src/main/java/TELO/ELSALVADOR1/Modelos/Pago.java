package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Pago")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pagoID;

    @ManyToOne
    @JoinColumn(name = "ProfessionalID", nullable = false)
    private Profesional professional;

    @ManyToOne
    @JoinColumn(name = "MetodoPagoID", nullable = false)
    private MetodoPago metodoPago;

    @DecimalMin(value = "0.00", message = "El monto debe ser positivo")
    @Column(nullable = false)
    private BigDecimal monto;

    @Column(nullable = false)
    private LocalDateTime fechaPago = LocalDateTime.now();

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    // Getters y setters...
}
