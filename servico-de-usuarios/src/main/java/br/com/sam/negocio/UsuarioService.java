package br.com.sam.negocio;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.commons.collections4.IteratorUtils; // Pode precisar adicionar dependência se não vier com Spring Boot
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import br.com.sam.entidades.Usuario;
import br.com.sam.persistencia.UsuarioRepository;
import jakarta.validation.constraints.NotNull; // Import para @NotNull

@Service // Marca esta classe como um Serviço do Spring
public class UsuarioService {

    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private final UsuarioRepository usuarioRepo;

    // Injeção de Dependência: O Spring automaticamente fornece o UsuarioRepository
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepo = usuarioRepository;
    }

    public List<Usuario> getUsuarios() {
        logger.info("Buscando todos os usuários");
        Iterable<Usuario> lista = this.usuarioRepo.findAll();
        if (lista == null) {
            return new ArrayList<Usuario>();
        }
        // Converte o Iterable retornado pelo findAll para uma List
        return IteratorUtils.toList(lista.iterator());
    }

    public Usuario getUsuarioById(@NotNull String id) {
        logger.info("Buscando usuário com ID: {}", id);
        Optional<Usuario> obj = this.usuarioRepo.findById(id);
        if (obj.isEmpty()) {
            logger.warn("Usuário com ID {} não encontrado", id);
            return null; // Ou lançar uma exceção específica
        }
        return obj.get();
    }

    public List<Usuario> getUsuariosByNome(@NotNull String nome) {
        logger.info("Buscando usuários com nome contendo: {}", nome);
         // O método findByNome já existe no nosso Repository
        List<Usuario> lista = this.usuarioRepo.findByNome(nome);
        if (lista == null) {
            return new ArrayList<Usuario>();
        }
        return lista;
    }

    public Usuario saveUsuario(@NotNull Usuario usuario) throws Exception {
        logger.info("Salvando usuário: {}", usuario.getNome());

        // Validação simples (exemplo)
        if (ObjectUtils.isEmpty(usuario.getNome()) || ObjectUtils.isEmpty(usuario.getEmail())) {
             throw new IllegalArgumentException("Nome e Email são obrigatórios.");
        }
        // Em um caso real, validaríamos se o email já existe, etc.

        return this.usuarioRepo.save(usuario);
    }

    public Usuario updateUsuario(@NotNull String id, @NotNull Usuario usuario) throws Exception {
         logger.info("Atualizando usuário com ID: {}", id);
         // Verifica se o usuário existe antes de atualizar
         if (getUsuarioById(id) == null) {
             throw new Exception("Usuário com ID " + id + " não encontrado para atualização.");
         }
         usuario.setId(id); // Garante que o ID correto está sendo atualizado
         return this.usuarioRepo.save(usuario);
    }

    public void deleteUsuario(@NotNull String id) throws Exception {
        logger.info("Excluindo usuário com ID: {}", id);
        // Verifica se o usuário existe antes de deletar
         if (getUsuarioById(id) == null) {
             throw new Exception("Usuário com ID " + id + " não encontrado para exclusão.");
         }
        this.usuarioRepo.deleteById(id);
        logger.info("Usuário com ID {} excluído com sucesso", id);
    }
}