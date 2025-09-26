package com.encuestas.resource;

import com.encuestas.entity.EncuestaEntity;
import com.encuestas.service.EncuestaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/encuestas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EncuestaResource {

    @Inject
    EncuestaService service;

    @POST
    public Response crearEncuesta(EncuestaEntity encuesta) {
        service.crearEncuesta(encuesta);
        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    public List<EncuestaEntity> listarEncuestas() {
        return service.listarEncuestas();
    }

    @GET
    @Path("/{id}")
    public Response buscarEncuesta(@PathParam("id") Long id) {
        EncuestaEntity encuesta = service.buscarPorId(id);
        return encuesta != null ? Response.ok(encuesta).build()
                               : Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizarEncuesta(@PathParam("id") Long id, EncuestaEntity nuevaEncuesta) {
    EncuestaEntity encuesta = service.buscarPorId(id);
    if(encuesta == null) return Response.status(Response.Status.NOT_FOUND).build();

    encuesta.titulo = nuevaEncuesta.titulo;

    // Actualizar preguntas de forma segura
    encuesta.preguntas.clear();
    if(nuevaEncuesta.preguntas != null) {
        encuesta.preguntas.addAll(nuevaEncuesta.preguntas);
    }

    // Al devolver la entidad gestionada, el id estará presente
    return Response.ok(encuesta).build();
}

    @DELETE
    @Path("/{id}")
    public Response eliminarEncuesta(@PathParam("id") Long id) {
        boolean deleted = service.eliminarEncuesta(id);
        return deleted ? Response.noContent().build()
                       : Response.status(Response.Status.NOT_FOUND).build();
    }
}
