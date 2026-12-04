package org.tux.person;

import io.quarkus.data.hibernate.RecordEntity;
import io.quarkus.data.hibernate.RecordRepository;
import io.quarkus.data.hibernate.WithId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "pessoa")
public class PessoaEntity implements RecordEntity.CustomId {

    @Id
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    public UUID id;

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
