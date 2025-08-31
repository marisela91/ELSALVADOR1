package TELO.ELSALVADOR1.Controladores;

import TELO.ELSALVADOR1.Modelos.Rol;
import TELO.ELSALVADOR1.Servicios.Interfaces.IRolService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")
public class RolController {

    private final IRolService rolService;

    public RolController(IRolService rolService) {
        this.rolService = rolService;
    }

    @GetMapping
    public String mostrarRoles(Model model) {
        model.addAttribute("rol", new Rol());
        model.addAttribute("roles", rolService.obtenerTodos());
        return "roles/roles";
    }

    @PostMapping("/guardar")
    public String guardarRol(@ModelAttribute Rol rol, Model model) {
        Rol guardado = rolService.crearOEditar(rol);
        model.addAttribute("rol", new Rol());
        model.addAttribute("roles", rolService.obtenerTodos());
        model.addAttribute("rolGuardado", guardado);
        return "roles/roles";
    }

    @GetMapping("/editar/{id}")
    public String editarRol(@PathVariable Integer id, Model model) {
        Rol rol = rolService.obtenerPorId(id);
        model.addAttribute("rol", rol);
        model.addAttribute("roles", rolService.obtenerTodos());
        return "roles/roles";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarRol(@PathVariable Integer id, Model model) {
        rolService.eliminarPorId(id);
        model.addAttribute("rol", new Rol());
        model.addAttribute("roles", rolService.obtenerTodos());
        return "roles/roles";
    }
}
