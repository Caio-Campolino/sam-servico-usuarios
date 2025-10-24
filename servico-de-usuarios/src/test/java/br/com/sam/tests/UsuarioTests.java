package br.com.sam.tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

// *** IMPORTAÇÃO ADICIONADA ***
import org.springframework.test.context.TestPropertySource; 

import br.com.sam.entidades.Usuario;
import br.com.sam.persistencia.DynamoDBConfig; // Nossa config
import br.com.sam.persistencia.UsuarioRepository;
import org.junit.Assert;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = {DynamoDBConfig.class}) // Aponta para nossa classe de Config

// *** ANOTAÇÃO ADICIONADA ***
// Diz ao Spring para carregar este arquivo de propriedades ANTES de rodar o teste
@TestPropertySource(locations = "file:/home/caiocampolino/sam-config/application.properties")

public class UsuarioTests {

    private static final Logger logger = LoggerFactory.getLogger(UsuarioTests.class);

    @Autowired
    private UsuarioRepository repository;

    @Test
    public void teste1Criacao() {
        logger.info("Criando objetos...");
        Usuario u1 = new Usuario(null, "Caio Campolino", "caio@email.com", "senha123");
        repository.save(u1);
        
        Usuario u2 = new Usuario(null, "Elliot Alderson", "fsociety@email.com", "senha456");
        repository.save(u2);
        
        logger.info("Pesquisando todos...");
        Iterable<Usuario> lista = repository.findAll();
        Assert.assertNotNull(lista);
        
        for (Usuario u : lista) {
            logger.info("Encontrado: " + u);
        }
    }
    
    @Test
    public void teste2BuscaPorNome() {
        logger.info("Pesquisando por nome 'Caio Campolino'...");
        List<Usuario> lista = repository.findByNome("Caio Campolino");
        Assert.assertTrue("Deveria encontrar Caio Campolino", lista.size() > 0);
        logger.info("Encontrado: " + lista.get(0));
    }

    @Test
    public void teste3Exclusao() {
        logger.info("Excluindo objetos...");
        // Garante que o usuário existe antes de tentar deletar
        Usuario uDelete = new Usuario(null, "UsuarioParaDeletar", "deletar@email.com", "123");
        repository.save(uDelete);
        
        List<Usuario> lista = repository.findByNome("UsuarioParaDeletar");
        Assert.assertFalse("Deveria ter encontrado um usuário para deletar", lista.isEmpty());

        for (Usuario u : lista) {
            logger.info("Excluindo: " + u.getId());
            repository.delete(u);
        }
        
        lista = repository.findByNome("UsuarioParaDeletar");
        Assert.assertTrue("Usuário deveria ter sido excluído", lista.isEmpty());
        logger.info("Exclusão feita com sucesso.");
    }
}
