package br.universidade.libraryapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import br.universidade.libraryapi.controller.dto.ClientDTO;
import br.universidade.libraryapi.controller.mappers.ClientMapper;
import br.universidade.libraryapi.model.Client;
import br.universidade.libraryapi.service.ClientService;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
@Slf4j
public class ClientController {

    private final ClientService service;
    private final ClientMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('GERENTE')")
    public void salvar(@RequestBody @Valid ClientDTO dto){
        Client client = mapper.toEntity(dto);
        log.trace("Salvando client: {}", client.getClientId());
        service.salvar(client);

    }
}
