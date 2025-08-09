package com.example.resources;

import com.example.models.Antivirus;
import com.example.service.AntivirusService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;

@Path("/api/antivirus")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AntivirusResource {

    @Inject
    AntivirusService antivirusService;

    @GET
    public List<Antivirus> getAll() {
        return antivirusService.listAllAntivirus();
    }

    @POST
    public Response addAntivirus(Antivirus antivirus) {
        Antivirus createdAntivirus = antivirusService.createAntivirus(antivirus);
        return Response.status(Response.Status.CREATED).entity(createdAntivirus).build();
    }

    @GET
    @Path("/{id}")
    public Antivirus getById(@PathParam("id") Long id) {
        return antivirusService.getAntivirusById(id);
    }

}

