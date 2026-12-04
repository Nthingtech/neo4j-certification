package org.tux.person;

import java.util.Objects;
import java.util.UUID;

public record Pessoa(UUID id, String nome, String email) {
    public Pessoa {
        Objects.requireNonNull(id, "id é obrigatório");
        validar(nome, email);
    }

    public static void validar(String nome, String email) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("nome é obrigatório");
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("email é obrigatório");
    }
}
