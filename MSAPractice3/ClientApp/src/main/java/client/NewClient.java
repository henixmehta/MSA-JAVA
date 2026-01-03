/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package client;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.ConfigProvider;
import org.eclipse.microprofile.rest.client.annotation.ClientHeaderParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 *
 * @author Henil
 */
@RegisterRestClient(baseUri = "http://localhost:8085/ServerApp/rest/example")
public interface NewClient {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String get();

    @ClientHeaderParam(name = "Authorization", value = "{getToken}")
    @GET
    @Path("/getdestricts")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDestrict();

    @ClientHeaderParam(name = "Authorization", value = "{getToken}")
    @GET
    @Path("/land/{id}")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDestricts(@PathParam("id") int id);

    default String getToken() {
        Config config = ConfigProvider.getConfig();
        String token = "Bearer " + config.getValue("jwt", String.class);
        return token;
    }
}
