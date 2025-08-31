package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "MetodoPago")
public class MetodoPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer metodoPagoID;

    @NotBlank(message = "El nombre del método de pago es obligatorio")
    @Column(nullable = false, unique = true, length = 100)
    private String nombreMetodoPago;

    public Integer getMetodoPagoID() {
        return metodoPagoID;
    }

    public void setMetodoPagoID(Integer metodoPagoID) {
        this.metodoPagoID = metodoPagoID;
    }

    public String getNombreMetodoPago() {
        return nombreMetodoPago;
    }

    public void setNombreMetodoPago(String nombreMetodoPago) {
        this.nombreMetodoPago = nombreMetodoPago;
    }

    // Getters y setters...
}
