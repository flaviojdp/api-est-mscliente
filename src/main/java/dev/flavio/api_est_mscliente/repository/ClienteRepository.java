package dev.flavio.api_est_mscliente.repository;

import dev.flavio.api_est_mscliente.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
