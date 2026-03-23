package acc.springBoot.contato;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication // Adicione esta anotação
@RestController
@RequestMapping("/contatos")
public class ContatoApplication {

    // ESTE MÉTODO É O QUE ESTÁ FALTANDO:
    public static void main(String[] args) {
        SpringApplication.run(ContatoApplication.class, args);
    }

    @GetMapping
    public String listarContatos() {
        return "Lista de contatos retornada com sucesso!";
    }

    @PostMapping
    public String criarContato() {
        return "Contato criado com sucesso!";
    }

    @PutMapping
    public String atualizarContato() {
        return "Contato atualizado com sucesso!";
    }

    @DeleteMapping
    public String deletarContato() {
        return "Contato deletado com sucesso!";
    }
}