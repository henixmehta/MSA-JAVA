/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package client;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.ConfigProvider;
import org.eclipse.microprofile.rest.client.annotation.ClientHeaderParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 *
 * @author Henil
 */
@RegisterRestClient(baseUri = "http://localhost:8085/MSAResource/rest/exmple")
public interface NewClient {

    @GET
    @ClientHeaderParam(name = "Authorization", value = "{getToken}")
    @Produces(MediaType.TEXT_PLAIN)
    @RolesAllowed("admin")
    public Response get();

    @GET
    @ClientHeaderParam(name = "Authorization", value = "{getToken}")
    @Path("/getcate")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response getcate();

    @GET
    @ClientHeaderParam(name = "Authorization", value = "{getToken}")
    @Path("/getProduct")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response getProduct();

    @GET
    @Path("/getProductByCate/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response getProductByCategory(@PathParam("id") int id);

    @GET
    @ClientHeaderParam(name = "Authorization", value = "{getToken}")
    @Path("/getProductByname/{name}")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response getProductByName(@PathParam("name") int name);

    default String getToken() {
        Config config = ConfigProvider.getConfig();
        String token = config.getValue("jwt", String.class);
        return token;
    }

}
