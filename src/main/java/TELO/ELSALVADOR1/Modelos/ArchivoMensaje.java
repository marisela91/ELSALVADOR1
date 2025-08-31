package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "ArchivoMensaje")
public class ArchivoMensaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer archivoMensajeID;

    @ManyToOne
    @JoinColumn(name = "MensajeID", nullable = false)
    private Mensaje mensaje;

    @Column(nullable = false, length = 255)
    private String rutaArchivo;

    @Column(nullable = false, length = 50)
    private String tipoArchivo;

    public Mensaje getMensaje() {
        return mensaje;
    }

    public void setMensaje(Mensaje mensaje) {
        this.mensaje = mensaje;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    // Getters y setters...
}
