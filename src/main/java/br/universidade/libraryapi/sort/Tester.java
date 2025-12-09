package br.universidade.libraryapi.sort;

//PODE EXXXCLUIR DEPOIS SO P TESTAR
import br.universidade.libraryapi.model.Livro;
import br.universidade.libraryapi.repository.LivroRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Tester implements CommandLineRunner {

    @Autowired
    private LivroRepository repository;

    @Autowired
    private Computer<Livro> ordenador;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("INICIANDO DEMONSTRAÇÃO");

        // 1. Busca dados do banco
        List<Livro> livros = repository.findAll();

        if (livros.isEmpty()) {
            System.out.println("O banco está vazio! Cadastre livros via Postman/Swagger para testar.");
            return;
        }

        System.out.println("\nLISTA ORIGINAL (Do Banco):");
        imprimir(livros);

        // 2. Bagunça
        ordenador.baguncar(livros);
        System.out.println("\nLISTA BAGUNÇADA:");
        imprimir(livros);

        // 3. Ordena (Heap Sort)
        ordenador.ordenar(livros, (l1, l2) -> {
            String t1 = l1.getTitulo();
            String t2 = l2.getTitulo();
            return t1.compareToIgnoreCase(t2);
        });

        System.out.println("\nLISTA ORDENADA (Heap Sort):");
        imprimir(livros);

        System.out.println("=======================================================\n\n");
    }

    private void imprimir(List<Livro> lista) {
        for (Livro l : lista) {
            System.out.println(" [" + l.getId() + "] " + l.getTitulo());
        }
    }
}