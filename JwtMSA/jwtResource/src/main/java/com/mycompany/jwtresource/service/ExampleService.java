package com.mycompany.jwtresource.service;

import ejb.DoctorAppoiment;
import ejb.DoctorAppoimentLocal;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/example")
public class ExampleService {

    @EJB
    DoctorAppoimentLocal dl;

    @GET
    @Path("/test")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response get() {
        return Response.ok("Hello, world!").build();
    }

    @GET
    @Path("/getDoctor")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDoctor() {
        List<DoctorAppoiment> docs = dl.findAll();
        return Response.ok(docs).build();
    }

}
