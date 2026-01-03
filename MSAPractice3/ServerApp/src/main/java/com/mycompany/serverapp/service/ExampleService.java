package com.mycompany.serverapp.service;

import ejb.ReportBean;
import ejb.ReportBeanLocal;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/example")
public class ExampleService {

    @EJB
    ReportBeanLocal cbl;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String get() {
        return "Hello, world!";
    }

    @GET
    @Path("/getdestricts")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDestrict() {
        return Response.ok(cbl.getDestricts()).build();
    }

    @GET
    @Path("/land/{id}")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDestricts(@PathParam("id") int id) {
        return Response.ok(cbl.getFertileLabdByDestrict(id)).build();
    }
}
