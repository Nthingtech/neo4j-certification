package org.tux.person;

import io.quarkus.data.hibernate.RecordEntity;
import io.quarkus.data.hibernate.RecordRepository;
import io.quarkus.data.hibernate.WithId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "pessoa")
public class PessoaEntity extends WithId.AutoUUIDv7 implements RecordEntity.CustomId {

    @Column(nullable = false)
    public String nome;

    @Column(nullable = false)
    public String email;

    Pessoa toPessoa() {
        return new Pessoa(id, nome, email);
    }

    public interface Repo extends RecordRepository.CustomId<PessoaEntity, UUID> {
    }
}
