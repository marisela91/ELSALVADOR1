package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Mensaje")
public class Mensaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer mensajeID;

    @ManyToOne
    @JoinColumn(name = "ChatID", nullable = false)
    private Chat chat;

    @ManyToOne
    @JoinColumn(name = "UsuarioID", nullable = false)
    private Usuario usuario;

    @Column(length = 1000)
    private String mensajeTexto;

    @Column(nullable = false)
    private LocalDateTime fechaEnvio = LocalDateTime.now();

    // Getters y setters...
}
