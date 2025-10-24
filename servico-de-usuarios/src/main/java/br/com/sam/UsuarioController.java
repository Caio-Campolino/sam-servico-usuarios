package br.com.sam.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity; // Usado para respostas mais detalhadas
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*; // Importa todas as anotações do Spring Web

import br.com.sam.entidades.Usuario;
import br.com.sam.negocio.UsuarioService;
import jakarta.validation.constraints.NotNull;

@RestController // Marca esta classe como um Controller REST
@RequestMapping(path = "/usuarios", produces = MediaType.APPLICATION_JSON_VALUE) // Define o path base e o tipo de resposta
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Injeção de Dependência do Serviço
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // --- Endpoints ---

    // GET /sam-api/usuarios -> Retorna todos os usuários
    @GetMapping(value = "")
    public List<Usuario> getUsuarios() {
        return usuarioService.getUsuarios();
    }

    // GET /sam-api/usuarios/{id} -> Retorna um usuário pelo ID
    @GetMapping(value = "/{id}")
    public ResponseEntity<Usuario> getUsuarioById(@PathVariable String id) {
         Usuario usuario = usuarioService.getUsuarioById(id);
         if (usuario != null) {
             return ResponseEntity.ok(usuario); // Retorna 200 OK com o usuário
         } else {
             return ResponseEntity.notFound().build(); // Retorna 404 Not Found
         }
    }

    // GET /sam-api/usuarios/buscarPorNome?nome=Caio -> Busca usuários pelo nome
    @GetMapping(value = "/buscarPorNome")
    public List<Usuario> getUsuariosByNome(@RequestParam String nome) {
         // @RequestParam pega o parâmetro da URL (?nome=...)
        return usuarioService.getUsuariosByNome(nome);
    }

    // POST /sam-api/usuarios -> Cria um novo usuário
    @PostMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE) // Define que recebe JSON
    @ResponseStatus(HttpStatus.CREATED) // Retorna 201 Created em caso de sucesso
    public Usuario createUsuario(@RequestBody @NotNull Usuario usuario) throws Exception {
        // @RequestBody pega o JSON do corpo da requisição e converte para objeto Usuario
        return usuarioService.saveUsuario(usuario);
    }

    // PUT /sam-api/usuarios/{id} -> Atualiza um usuário existente
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Usuario> updateUsuario(@PathVariable String id, @RequestBody @NotNull Usuario usuario) {
        try {
             Usuario usuarioAtualizado = usuarioService.updateUsuario(id, usuario);
             return ResponseEntity.ok(usuarioAtualizado); // Retorna 200 OK com o usuário atualizado
        } catch (Exception e) {
             // Se o usuário não foi encontrado no service, retorna 404
             return ResponseEntity.notFound().build(); 
        }
    }

    // DELETE /sam-api/usuarios/{id} -> Exclui um usuário
    @DeleteMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Retorna 204 No Content em caso de sucesso
    public void deleteUsuario(@PathVariable String id) throws Exception {
         usuarioService.deleteUsuario(id);
    }

    // --- Tratamento de Exceções (Exemplo Básico) ---
    // Você pode criar classes @ControllerAdvice para tratamentos mais robustos
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleIllegalArgumentException(IllegalArgumentException ex) {
        return ex.getMessage(); // Retorna a mensagem da exceção com status 400
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.NOT_FOUND) // Mapeia outras exceções para 404 (simplificado)
    public String handleGenericException(Exception ex) {
        return ex.getMessage();
    }
}