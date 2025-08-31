package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Chat")

public class Chat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer chatID;

    @ManyToOne
    @JoinColumn(name = "ClienteID", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "ProfessionalID", nullable = false)
    private Profesional professional;

    @Column(nullable = false)
    private LocalDateTime fechaInicio = LocalDateTime.now();

    // Getters y setters...
}
