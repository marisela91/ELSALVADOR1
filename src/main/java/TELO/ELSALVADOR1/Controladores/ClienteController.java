package TELO.ELSALVADOR1.Controladores;

import TELO.ELSALVADOR1.Modelos.Cliente;
import TELO.ELSALVADOR1.Modelos.Usuario;
import TELO.ELSALVADOR1.Servicios.Interfaces.IClienteService;
import TELO.ELSALVADOR1.Servicios.Interfaces.IUsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final IClienteService clienteService;
    private final IUsuarioService usuarioService;

    public ClienteController(IClienteService clienteService, IUsuarioService usuarioService) {
        this.clienteService = clienteService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String mostrarClientes(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("clientes", clienteService.obtenerTodos());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "clientes/clientes";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@ModelAttribute Cliente cliente,
                                 @RequestParam("usuarioID") Integer usuarioID,
                                 Model model) {

        Usuario usuario = usuarioService.obtenerPorId(usuarioID);
        cliente.setUsuario(usuario);

        Cliente guardado = clienteService.crearOEditar(cliente);

        model.addAttribute("cliente", new Cliente());
        model.addAttribute("clientes", clienteService.obtenerTodos());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        model.addAttribute("clienteGuardado", guardado);

        return "clientes/clientes";
    }

    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable Integer id, Model model) {
        model.addAttribute("cliente", clienteService.obtenerPorId(id));
        model.addAttribute("clientes", clienteService.obtenerTodos());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "clientes/clientes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable Integer id, Model model) {
        clienteService.eliminarPorId(id);
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("clientes", clienteService.obtenerTodos());
        model.addAttribute("usuarios", usuarioService.obtenerTodos());
        return "clientes/clientes";
    }
}
