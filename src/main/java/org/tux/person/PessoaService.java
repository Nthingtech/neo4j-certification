package org.tux.person;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class PessoaService {

    @Inject
    PessoaEntity.Repo pessoas;

    @Inject
    OutboxEvento.Repo outbox;

    @Inject
    Event<OutboxEventoCriado> campainha;

    @Transactional
    public Pessoa criar(String nome, String email) {
        Pessoa.validar(nome, email);

        var e = new PessoaEntity();
        e.nome = nome;
        e.email = email;
        pessoas.insert(e);

        registrarEvento(e.id);
        return e.toPessoa();
    }

    @Transactional
    public Optional<Pessoa> atualizar(UUID id, String nome, String email) {
        PessoaEntity e = pessoas.findByIdOptional(id).orElse(null);
        if (e == null) return Optional.empty();

        Pessoa atualizada = new Pessoa(id, nome, email);
        e.nome = atualizada.nome();
        e.email = atualizada.email();
        pessoas.update(e);

        registrarEvento(id);
        return Optional.of(atualizada);
    }

    @Transactional
    public boolean remover(UUID id) {
        boolean apagou = pessoas.deleteById(id);
        if (apagou) registrarEvento(id);
        return apagou;
    }

    @Transactional
    public Optional<Pessoa> buscar(UUID id) {
        return pessoas.findByIdOptional(id).map(PessoaEntity::toPessoa);
    }

    private void registrarEvento(UUID pessoaId) {
        var  evento = new OutboxEvento();
        evento.pessoaId = pessoaId;
        outbox.insert(evento);
        campainha.fire(new OutboxEventoCriado(evento.id));
    }
}
