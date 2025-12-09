package br.universidade.libraryapi.config;

import br.universidade.libraryapi.model.Autor;
import br.universidade.libraryapi.model.GeneroLivro; // Certifique-se de importar o Enum
import br.universidade.libraryapi.model.Livro;
import br.universidade.libraryapi.model.Usuario;
import br.universidade.libraryapi.repository.AutorRepository;
import br.universidade.libraryapi.repository.LivroRepository;
import br.universidade.libraryapi.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Configuration
@Profile("local")
@Slf4j
@Order(1)
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        // 1. Seed de Usuários
        if (usuarioRepository.count() == 0) {
            log.info("--- SEED: Gerando Usuários Padrão ---");
            seedUsuarios();
        }

        // 2. Seed de Autores e Livros
        if (autorRepository.count() == 0 || livroRepository.count() == 0) {
            log.info("--- SEED: Gerando Autores e Livros ---");
            seedAutoresELivros();
        }
    }

    private void seedUsuarios() {
        Usuario gerente = new Usuario();
        gerente.setLogin("gerente");
        gerente.setEmail("gerente@universidade.br");
        gerente.setSenha(passwordEncoder.encode("12345678"));
        gerente.setRoles(List.of("GERENTE"));

        Usuario operador = new Usuario();
        operador.setLogin("operador");
        operador.setEmail("operador@universidade.br");
        operador.setSenha(passwordEncoder.encode("12345678"));
        operador.setRoles(List.of("OPERADOR"));

        usuarioRepository.saveAll(List.of(gerente, operador));
        log.info("--- SEED: Usuários criados com sucesso ---");
    }

    private void seedAutoresELivros() {
        Usuario gerente = usuarioRepository.findByLogin("gerente");

        // --- Criando Autores ---


        Autor autorGeorge = new Autor();
        autorGeorge.setNome("George R. R. Martin"); // Max 100 chars
        autorGeorge.setDataNascimento(LocalDate.of(1948, 9, 20));
        autorGeorge.setNacionalidade("Norte-Americano"); // Max 50 chars
        autorGeorge.setUsuario(gerente); // Relação ManyToOne


        Autor autorRowling = new Autor();
        autorRowling.setNome("J. K. Rowling");
        autorRowling.setDataNascimento(LocalDate.of(1965, 7, 31));
        autorRowling.setNacionalidade("Britânica");
        autorRowling.setUsuario(gerente);


        Autor autorMachado = new Autor();
        autorMachado.setNome("Machado de Assis");
        autorMachado.setDataNascimento(LocalDate.of(1839, 6, 21));
        autorMachado.setNacionalidade("Brasileiro");
        autorMachado.setUsuario(gerente);

        // Salvando Autores
        autorRepository.saveAll(List.of(autorGeorge, autorRowling, autorMachado));


        // --- Criando Livros ---


        Livro gameOfThrones = new Livro();
        gameOfThrones.setTitulo("Game of Thrones");
        gameOfThrones.setIsbn("978-0553103540");
        gameOfThrones.setDataPublicacao(LocalDate.of(1996, 8, 1));
        gameOfThrones.setGenero(GeneroLivro.FANTASIA);
        gameOfThrones.setPreco(BigDecimal.valueOf(59.90));
        gameOfThrones.setAutor(autorGeorge);
        gameOfThrones.setUsuario(gerente);


        Livro harryPotter = new Livro();
        harryPotter.setTitulo("Harry Potter e a Pedra Filosofal");
        harryPotter.setIsbn("978-8532523051");
        harryPotter.setDataPublicacao(LocalDate.of(1997, 6, 26));
        harryPotter.setGenero(GeneroLivro.FANTASIA);
        harryPotter.setPreco(BigDecimal.valueOf(49.90));
        harryPotter.setAutor(autorRowling);
        harryPotter.setUsuario(gerente);


        Livro domCasmurro = new Livro();
        domCasmurro.setTitulo("Dom Casmurro");
        domCasmurro.setIsbn("978-8594318595");
        domCasmurro.setDataPublicacao(LocalDate.of(1899, 1, 1));
        domCasmurro.setGenero(GeneroLivro.ROMANCE);
        domCasmurro.setPreco(BigDecimal.valueOf(29.90));
        domCasmurro.setAutor(autorMachado);
        domCasmurro.setUsuario(gerente);


        Livro clashOfKings = new Livro();
        clashOfKings.setTitulo("Clash of Kings");
        clashOfKings.setIsbn("978-0553108033");
        clashOfKings.setDataPublicacao(LocalDate.of(1998, 11, 16));
        clashOfKings.setGenero(GeneroLivro.FANTASIA);
        clashOfKings.setPreco(BigDecimal.valueOf(65.50));
        clashOfKings.setAutor(autorGeorge);
        clashOfKings.setUsuario(gerente);

        livroRepository.saveAll(List.of(gameOfThrones, harryPotter, domCasmurro, clashOfKings));

        log.info("--- SEED: Autores e Livros criados com sucesso ---");
    }
}