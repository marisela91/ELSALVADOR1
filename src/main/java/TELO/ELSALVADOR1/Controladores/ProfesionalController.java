package TELO.ELSALVADOR1.Controladores;

import TELO.ELSALVADOR1.Modelos.Profesional;
import TELO.ELSALVADOR1.Modelos.Usuario;
import TELO.ELSALVADOR1.Servicios.Interfaces.IProfesionalService;
import TELO.ELSALVADOR1.Servicios.Interfaces.IUsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/profesionales")
public class ProfesionalController {

    private final IProfesionalService profesionalService;
    private final IUsuarioService usuarioService;

    public ProfesionalController(IProfesionalService profesionalService, IUsuarioService usuarioService) {
        this.profesionalService = profesionalService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String mostrarProfesionales(Model model) {
        model.addAttribute("profesional", new Profesional());
        model.addAttribute("profesionales", profesionalService.obtenerTodos());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "profesionales/profesionales";
    }

    @PostMapping("/guardar")
    public String guardarProfesional(@ModelAttribute Profesional profesional,
                                     @RequestParam("usuarioID") Integer usuarioID,
                                     Model model) {

        Usuario usuario = usuarioService.obtenerPorId(usuarioID);
        profesional.setUsuario(usuario);

        Profesional guardado = profesionalService.crearOEditar(profesional);

        model.addAttribute("profesional", new Profesional());
        model.addAttribute("profesionales", profesionalService.obtenerTodos());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        model.addAttribute("profesionalGuardado", guardado);

        return "profesionales/profesionales";
    }

    @GetMapping("/editar/{id}")
    public String editarProfesional(@PathVariable Integer id, Model model) {
        model.addAttribute("profesional", profesionalService.obtenerPorId(id));
        model.addAttribute("profesionales", profesionalService.obtenerTodos());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "profesionales/profesionales";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProfesional(@PathVariable Integer id, Model model) {
        profesionalService.eliminarPorId(id);
        model.addAttribute("profesional", new Profesional());
        model.addAttribute("profesionales", profesionalService.obtenerTodos());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "profesionales/profesionales";
    }
}
