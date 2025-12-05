package br.universidade.libraryapi.controller.mappers;

import org.mapstruct.Mapper;
import br.universidade.libraryapi.controller.dto.AutorDTO;
import br.universidade.libraryapi.controller.dto.DetalhesAutorDTO;
import br.universidade.libraryapi.model.Autor;

@Mapper(componentModel = "spring")
public interface AutorMapper {

    Autor toEntity(AutorDTO dto);

    DetalhesAutorDTO toDTO(Autor autor);
}
