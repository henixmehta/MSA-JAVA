package com.mycompany.msaresource.service;

import ejb.ReportBeanLocal;
import entity.CategoryTbl;
import entity.ProductTbl;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/example")
public class ExampleService {

    @EJB
    ReportBeanLocal rbl;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @RolesAllowed("admin")
    public Response get() {
        return Response.ok("Hello, world!").build();
    }

    @GET
    @Path("/getcate")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response getcate() {
        List<CategoryTbl> cate = rbl.getCategory();
        return Response.ok(cate).build();
    }

    @GET
    @Path("/getProduct")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response getProduct() {
        List<ProductTbl> p = rbl.getProduct();
        return Response.ok(p).build();
    }
    
    
    @GET
    @Path("/getProductByCate/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response getProductByCategory(@PathParam("id") int id) {
        List<ProductTbl> p = rbl.getProductByCategory(id);
        return Response.ok(p).build();
    }

    @GET
    @Path("/getProductByname/{name}")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response getProductByName(@PathParam("name") int name) {
        List<ProductTbl> p = rbl.getProductByProductName(name);
        return Response.ok(p).build();
    }
}
