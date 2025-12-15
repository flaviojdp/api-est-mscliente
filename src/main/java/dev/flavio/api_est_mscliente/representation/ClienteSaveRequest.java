package dev.flavio.api_est_mscliente.representation;

import dev.flavio.api_est_mscliente.model.Cliente;

public record ClienteSaveRequest(String nome,
                                 String cpf,
                                 Integer idade) {
    public Cliente toModel() {
        return new Cliente(nome, cpf, idade);
    }
}
