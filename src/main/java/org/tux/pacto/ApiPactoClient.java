package org.tux.pacto;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.awt.*;

@RegisterRestClient(configKey = "api-pacto")
public interface ApiPactoClient {

    @GET
    @Path("/clientes/alunoColaborador")
    @Produces(MediaType.APPLICATION_JSON)
    String buscarClientes(@HeaderParam("Authorization") String authorization,
                          @HeaderParam("empresaId") String empresaId,
                          @QueryParam("imprimir") boolean imprimir,
                          @QueryParam("page") int page,
                          @QueryParam("size") int size);
}
