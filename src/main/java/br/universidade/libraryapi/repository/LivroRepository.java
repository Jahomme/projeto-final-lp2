package br.universidade.libraryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import br.universidade.libraryapi.model.Autor;
import br.universidade.libraryapi.model.Livro;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LivroRepository extends JpaRepository<Livro, UUID>, JpaSpecificationExecutor<Livro> {

    List<Livro> findByAutor(Autor autor);

    Optional<Livro> findByIsbn(String isbn);

    boolean existsByAutor(Autor autor);
}
