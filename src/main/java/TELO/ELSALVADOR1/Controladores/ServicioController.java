package TELO.ELSALVADOR1.Controladores;

import TELO.ELSALVADOR1.Modelos.Servicio;
import TELO.ELSALVADOR1.Servicios.Interfaces.IServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/servicios")
public class ServicioController {

    private final IServicioService servicioService;

    public ServicioController(IServicioService servicioService) {
        this.servicioService = servicioService;
    }

    @GetMapping
    public String mostrarServicios(Model model) {
        model.addAttribute("servicio", new Servicio());
        model.addAttribute("servicios", servicioService.obtenerTodos());
        return "servicios/servicios";
    }

    @PostMapping("/guardar")
    public String guardarServicio(@ModelAttribute Servicio servicio, Model model) {
        Servicio guardado = servicioService.crearOEditar(servicio);
        model.addAttribute("servicio", new Servicio());
        model.addAttribute("servicios", servicioService.obtenerTodos());
        model.addAttribute("servicioGuardado", guardado);
        return "servicios/servicios";
    }

    @GetMapping("/editar/{id}")
    public String editarServicio(@PathVariable Integer id, Model model) {
        model.addAttribute("servicio", servicioService.obtenerPorId(id));
        model.addAttribute("servicios", servicioService.obtenerTodos());
        return "servicios/servicios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarServicio(@PathVariable Integer id, Model model) {
        servicioService.eliminarPorId(id);
        model.addAttribute("servicio", new Servicio());
        model.addAttribute("servicios", servicioService.obtenerTodos());
        return "servicios/servicios";
    }
}
