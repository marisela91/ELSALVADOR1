package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "Profesional")
public class Profesional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer profesionalID;

    @OneToOne
    @JoinColumn(name = "UsuarioID", nullable = false, unique = true)
    private Usuario usuario;

    @Column(length = 500)
    private String descripcion;

    @Column(length = 255)
    private String imagenPerfil;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setUsuarioID(Integer usuarioID) {

    }

    public Integer getProfesionalID() {
        return profesionalID;
    }

    public void setProfesionalID(Integer profesionalID) {
        this.profesionalID = profesionalID;
    }

    public String getImagenPerfil() {
        return imagenPerfil;
    }

    public void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    // Getters y setters...
}
