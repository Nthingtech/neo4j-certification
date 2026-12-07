package org.tux.person;

import io.quarkus.data.hibernate.RecordEntity;
import io.quarkus.data.hibernate.RecordRepository;
import jakarta.data.Limit;
import jakarta.data.repository.Query;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "outbox")
public class OutboxEvento extends RecordEntity {

    public UUID pessoaId;
    public Instant criadoEm = Instant.now();
    public Instant processadoEm;

    public interface Repo extends RecordRepository<OutboxEvento> {

        @Query("where processadoEm is null and criadoEm < :corte order by id")
        List<OutboxEvento> pendentesAntigos(Instant corte, Limit limite);
    }
}
