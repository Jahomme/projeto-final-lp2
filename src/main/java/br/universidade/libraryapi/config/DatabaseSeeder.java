package br.universidade.libraryapi.config;

import br.universidade.libraryapi.model.Usuario;
import br.universidade.libraryapi.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
@Profile("local")
@Slf4j
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.count() == 0) {
            log.info("--- SEED: Gerando Usuários Padrão ---");
            seedUsuarios();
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
}
