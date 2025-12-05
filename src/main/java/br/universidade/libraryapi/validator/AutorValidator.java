package br.universidade.libraryapi.validator;

import org.springframework.stereotype.Component;
import br.universidade.libraryapi.exceptions.RegistroDuplicadoException;
import br.universidade.libraryapi.model.Autor;
import br.universidade.libraryapi.repository.AutorRepository;

import java.util.Optional;

@Component
public class AutorValidator {

    private AutorRepository repository;

    public AutorValidator(AutorRepository repository) {
        this.repository = repository;
    }

    public void validar(Autor autor) {
        if(existeAutorCadastrado(autor)) {
            throw new RegistroDuplicadoException("Autor já cadastrado!");
        }
    }

    public boolean existeAutorCadastrado(Autor autor) {
        Optional<Autor> optionalAutor = repository.findByNomeAndDataNascimentoAndNacionalidade(
                autor.getNome(),
                autor.getDataNascimento(),
                autor.getNacionalidade()
        );

        if(autor.getId() == null) {
            return optionalAutor.isPresent();
        }

        return !autor.getId().equals(optionalAutor.get().getId()) && optionalAutor.isPresent();
    }
}
