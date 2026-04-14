package com.gabriel.crudclients.repositories;

import com.gabriel.crudclients.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}