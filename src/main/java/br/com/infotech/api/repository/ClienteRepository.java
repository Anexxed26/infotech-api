package br.com.infotech.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.infotech.api.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
