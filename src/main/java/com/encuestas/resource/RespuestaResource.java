package com.encuestas.resource;

import com.encuestas.entity.RespuestaUsuarioEntity;
import com.encuestas.repository.RespuestaUsuarioRepository;
import com.encuestas.service.ResultadoService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Map;

@Path("/respuestas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RespuestaResource {

    @Inject
    RespuestaUsuarioRepository respuestaRepo;

    @Inject
    ResultadoService resultadoService;

    @POST
    @Transactional
    public Response guardarRespuesta(RespuestaUsuarioEntity respuesta) {
        respuestaRepo.persist(respuesta);
        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    @Path("/resultados/{encuestaId}")
    public Response obtenerResultados(@PathParam("encuestaId") String encuestaId) {
        Map<String, Map<String, Long>> resultados = resultadoService.calcularResultados(encuestaId);
        return Response.ok(resultados).build();
    }
}
