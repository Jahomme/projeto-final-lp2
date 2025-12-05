package br.universidade.libraryapi.controller.mappers;

import org.mapstruct.Mapper;
import br.universidade.libraryapi.controller.dto.ClientDTO;
import br.universidade.libraryapi.model.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    Client toEntity(ClientDTO dto);

    ClientDTO toDTO(Client client);
}
