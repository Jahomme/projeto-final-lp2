package br.universidade.libraryapi.service;

import br.universidade.libraryapi.trie.Trie;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import br.universidade.libraryapi.model.GeneroLivro;
import br.universidade.libraryapi.model.Livro;
import br.universidade.libraryapi.model.Usuario;
import br.universidade.libraryapi.repository.LivroRepository;
import br.universidade.libraryapi.repository.specs.LivroSpecs;
import br.universidade.libraryapi.security.SecurityService;
import br.universidade.libraryapi.validator.LivroValidator;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final Trie trie = new Trie();
    private final LivroRepository repository;
    private final LivroValidator validator;
    private final SecurityService securityService;

    @EventListener(ApplicationReadyEvent.class)
    public void init() {
        repository.findAll().forEach(livro ->
                trie.insert(livro.getTitulo(), livro.getId())
        );
    }

    public Livro salvar(Livro livro){
        validator.validar(livro);
        Usuario usuarioLogado = securityService.obterUsuarioLogado();
        livro.setUsuario(usuarioLogado);
        Livro salvo =  repository.save(livro);
        trie.insert(salvo.getTitulo(), salvo.getId());

        return salvo;
    }

    public Optional<Livro> obterPorId(UUID id){
        return repository.findById(id);
    }

    public List<Livro> buscarPorPrefixo(String prefixo) {
        List<UUID> ids = trie.search(prefixo);

        return repository.findAllById(ids);
    }


    public void deletar(Livro livro){
        trie.remove(livro.getTitulo(), livro.getId());
        repository.delete(livro);
    }

    public Page<Livro> pesquisa(
            String isbn,
            String titulo,
            String nomeAutor,
            GeneroLivro genero,
            Integer anoPublicacao,
            Integer pagina,
            Integer tamanhoPagina
    ){

        Specification<Livro> specs = Specification.where((root, query, cb) -> cb.conjunction());

        if(isbn != null){
            specs = specs.and(LivroSpecs.isbnEqual(isbn));
        }

        if(titulo != null){
            specs = specs.and(LivroSpecs.tituloLike(titulo));
        }

        if(genero != null){
            specs = specs.and(LivroSpecs.generoEqual(genero));
        }


        if(anoPublicacao != null){
            specs = specs.and(LivroSpecs.anoPublicacaoEqual(anoPublicacao));
        }

        if(nomeAutor != null) {
            specs = specs.and(LivroSpecs.nomeAutorLike(nomeAutor));
        }

        Pageable pageRequest = PageRequest.of(pagina, tamanhoPagina);

        return repository.findAll(specs, pageRequest);
    }

    public void atualizar(Livro livro) {
        if(livro.getId() == null){
            throw new IllegalArgumentException ("Para atualizar, é necessário que o livro já esteja salvo no sistema!");
        }

        validator.validar(livro);

        repository.findById(livro.getId()).ifPresent(existing -> {
            if (!existing.getTitulo().equalsIgnoreCase(livro.getTitulo())) {
                trie.remove(existing.getTitulo(), livro.getId());
                trie.insert(livro.getTitulo(), livro.getId());
            }
        });

        repository.save(livro);

    }
}
