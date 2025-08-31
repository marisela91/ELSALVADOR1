package TELO.ELSALVADOR1.Controladores;

import TELO.ELSALVADOR1.Modelos.Rol;
import TELO.ELSALVADOR1.Modelos.Usuario;
import TELO.ELSALVADOR1.Servicios.Interfaces.IRolService;
import TELO.ELSALVADOR1.Servicios.Interfaces.IUsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final IUsuarioService usuarioService;
    private final IRolService rolService;

    public UsuarioController(IUsuarioService usuarioService, IRolService rolService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
    }

    @GetMapping
    public String mostrarUsuarios(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "usuarios/usuarios";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario,
                                 @RequestParam("rolID") Integer rolID,
                                 Model model) {
        // Buscar el rol por ID
        Rol rol = rolService.obtenerPorId(rolID);

        // Asignar el rol al usuario
        usuario.setRoles(List.of(rol));

        // Guardar usuario
        Usuario guardado = usuarioService.crearOEditar(usuario);

        // Recargar datos para la vista
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        model.addAttribute("usuarioGuardado", guardado);

        return "usuarios/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable Integer id, Model model) {
        Usuario usuario = usuarioService.obtenerPorId(id);
        model.addAttribute("usuario", usuario);
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "usuarios/usuarios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Integer id, Model model) {
        usuarioService.eliminarPorId(id);
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "usuarios/usuarios";
    }
}
