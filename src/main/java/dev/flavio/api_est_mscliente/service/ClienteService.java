package dev.flavio.api_est_mscliente.service;

import dev.flavio.api_est_mscliente.model.Cliente;
import dev.flavio.api_est_mscliente.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> findAll(){
        return repository.findAll();
    }

    public Cliente save(Cliente cliente){
        return repository.save(cliente);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

    public Optional<Cliente> findByCpf(String cpf) {
        return repository.findByCpf(cpf);
    }
}
