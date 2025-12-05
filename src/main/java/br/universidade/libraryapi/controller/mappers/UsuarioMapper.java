package br.universidade.libraryapi.controller.mappers;

import org.mapstruct.Mapper;
import br.universidade.libraryapi.controller.dto.UsuarioDTO;
import br.universidade.libraryapi.model.Usuario;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO dto);

    UsuarioDTO toDTO(Usuario autor);
}
