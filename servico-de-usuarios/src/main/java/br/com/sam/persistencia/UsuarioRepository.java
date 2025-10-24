package br.com.sam.persistencia;

import java.util.List;
import org.socialsignin.spring.data.dynamodb.repository.EnableScan;
import org.springframework.data.repository.CrudRepository;
import br.com.sam.entidades.Usuario;

@EnableScan // Habilita o scan no DynamoDB para queries customizadas [cite: 367]
public interface UsuarioRepository extends CrudRepository<Usuario, String> {

    // O Spring Data cria o método "findByNome" automaticamente [cite: 369]
    List<Usuario> findByNome(String nome);
}