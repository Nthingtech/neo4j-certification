package org.tux.pacto;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.neo4j.driver.Driver;

import java.util.Map;
import java.util.UUID;

@Path("/cargas")
public class PactoResource {

    private static final int TAMANHO_PAGINA = 50;
    private static final int LIMITE_PAGINAS = 200; // trava de segurança contra loop infinito

    @Inject
    @RestClient
    ApiPactoClient apiPactoClient;

    @Inject
    Driver driver;

    @ConfigProperty(name = "api-pacto.key")
    String apiKey;

    @ConfigProperty(name = "api-pacto.empresa-id")
    String empresaId;

    @POST
    public String load() {
        // Identifica esta carga: todas as páginas dela recebem o mesmo "lote"
        String lote = UUID.randomUUID().toString();
        int pagina = 0;
        boolean ultimaPagina = false;

        while (!ultimaPagina && pagina < LIMITE_PAGINAS) {
            // 1. Busca uma página de clientes na Pacto
            String json = apiPactoClient.buscarClientes(
                    "Bearer " + apiKey, empresaId, true, pagina, TAMANHO_PAGINA);

            // 2. Guarda a página crua no Neo4j e já pergunta se ela é a última
            var resultado = driver.executableQuery("""
                    CREATE (:Carga {lote: $lote, pagina: $pagina, json: $json, criadaEm: datetime()})
                    RETURN apoc.convert.fromJsonMap($json).last AS ultima
                    """)
                    .withParameters(Map.of("lote", lote, "pagina", pagina, "json", json))
                    .execute();

            ultimaPagina = resultado.records().getFirst().get("ultima").asBoolean(true);
            pagina++;
        }

        return "Carga " + lote + ": " + pagina + " página(s) salva(s) no Neo4j";
    }
}
