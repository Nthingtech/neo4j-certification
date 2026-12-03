package org.tux;

import java.util.UUID;

public record Pessoa(String id, String nome, String email) {
    public Pessoa {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("nome é obrigatório");
        if (email == null || email.isBlank())
            throw  new IllegalArgumentException("email é obrigatório");
    }

    public static Pessoa nova (String nome, String email) {
        return new Pessoa(UUID.randomUUID().toString(), nome, email);
    }
}
