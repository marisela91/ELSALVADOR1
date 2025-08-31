package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "UsuarioRol")
public class UsuarioRol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer usuarioRolID;

    @ManyToOne
    @JoinColumn(name = "UsuarioID", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "RolID", nullable = false)
    private Rol rol;

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Integer getUsuarioRolID() {
        return usuarioRolID;
    }

    public void setUsuarioRolID(Integer usuarioRolID) {
        this.usuarioRolID = usuarioRolID;
    }

    // Getters y setters...
}
