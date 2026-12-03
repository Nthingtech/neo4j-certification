package org.tux;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.neo4j.driver.Driver;

@ApplicationScoped
public class Neo4jSetup {
    @Inject
    Driver driver;

    void aoIniciar(@Observes StartupEvent ev) {
        driver.executableQuery("""
            CREATE CONSTRAINT pessoa_id IF NOT EXISTS
            FOR (p:Pessoa) REQUIRE p.id IS UNIQUE
            """).execute();
    }
}