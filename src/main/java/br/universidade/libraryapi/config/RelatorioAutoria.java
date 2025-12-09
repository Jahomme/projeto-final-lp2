package br.universidade.libraryapi.config;

import br.universidade.libraryapi.annotations.InfoAutor;
import br.universidade.libraryapi.controller.AutorController;
import br.universidade.libraryapi.controller.LivroController;
import br.universidade.libraryapi.sort.Computer;
import br.universidade.libraryapi.sort.Tester;
import br.universidade.libraryapi.trie.Trie;
import br.universidade.libraryapi.trie.TrieNode;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RelatorioAutoria implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("========================================");
        System.out.println("    RELATÓRIO DE AUTORIA DO PROJETO     ");
        System.out.println("========================================");

        List<Class<?>> classesParaVerificar = List.of(
                TrieNode.class,
                Trie.class,
                AutorController.class,
                LivroController.class,
                Computer.class,
                Tester.class
        );

        for (Class<?> classe : classesParaVerificar) {
            if (classe.isAnnotationPresent(InfoAutor.class)) {
                InfoAutor info = classe.getAnnotation(InfoAutor.class);

                System.out.println("Classe: " + classe.getSimpleName());
                System.out.println("  Autores: ");
                for(String nome : info.nomes()) {
                    System.out.println("   - " + nome);
                }
                System.out.println("  Data:  " + info.data());
                System.out.println("----------------------------------------");
            }
        }
    }
}
