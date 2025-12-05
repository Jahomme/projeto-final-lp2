package br.universidade.libraryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.universidade.libraryapi.model.Client;

import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {
    Client findByClientId(String clientId);
}
