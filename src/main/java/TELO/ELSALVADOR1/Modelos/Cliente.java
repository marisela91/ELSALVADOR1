package TELO.ELSALVADOR1.Modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "Cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer clienteID;
    @OneToOne
    @JoinColumn(name = "UsuarioID", nullable = false, unique = true)
    private Usuario usuario;
    @Column(length = 255)
    private String imagenPerfil;

    public Usuario getUsuario() {
        return usuario;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Integer getClienteID() {
        return clienteID;
    }

    public void setClienteID(Integer clienteID) {
        this.clienteID = clienteID;
    }

    public String getImagenPerfil() {
        return imagenPerfil;
    }

    public void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;

    }

    public Integer setUsuarioID(Integer usuarioID) {
        return usuarioID;
    }

    // Getters y setters...
}
