package TELO.ELSALVADOR1.Servicios.Implementaciones;

import TELO.ELSALVADOR1.Modelos.Chat;
import TELO.ELSALVADOR1.Repositorios.IChatRepository;
import TELO.ELSALVADOR1.Servicios.Interfaces.IChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChatService implements IChatService {
    @Autowired
    private IChatRepository chatRepository;

    public Page<Chat> obtenerTodosPaginados(Pageable pageable) {
        return chatRepository.findAll(pageable);
    }

    public List<Chat> obtenerTodos() {

        return chatRepository.findAll();
    }

    public Chat crearOEditar(Chat chat) {

        return chatRepository.save(chat);
    }

    public void eliminarPorId(Integer id) {
        chatRepository.deleteById(id);

    }

    public Chat obtenerPorId(Integer id) {
        Optional<Chat> chat = chatRepository.findById(id);

        return chat.orElse(null);
    }
}
