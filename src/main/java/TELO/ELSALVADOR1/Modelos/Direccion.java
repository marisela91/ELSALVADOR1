package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "Direccion")
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer direccionID;

    @ManyToOne
    @JoinColumn(name = "ClienteID")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "ProfessionalID")
    private Profesional professional;

    @ManyToOne
    @JoinColumn(name = "DepartamentoID", nullable = false)
    private Departamento departamento;

    @Column(nullable = false, length = 255)
    private String calle;

    @Column(nullable = false, length = 100)
    private String ciudad;

    @Column(length = 20)
    private String codigoZip;

    // Getters y setters...
}
