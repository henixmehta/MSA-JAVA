/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package client;

import entity.AutherTable;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.ConfigProvider;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.rest.client.annotation.ClientHeaderParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 *
 * @author Henil
 */
@RegisterRestClient(configKey = "myclient")
public interface NewClient {

//    @GET
//    @Produces(MediaType.TEXT_PLAIN)
//    public String get();
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @ClientHeaderParam(name = "Authorization", value = "{getToken}")
    @RolesAllowed("chief")
    public Response addAuth(@RequestBody AutherTable auth);

    @GET
    @Path("/getAuth")
    @Produces(MediaType.APPLICATION_JSON)
    @ClientHeaderParam(name = "Authorization", value = "{getToken}")
    @RolesAllowed("chief")
    public Response getAllAuth();

    default String getToken() {
        Config config = ConfigProvider.getConfig();
        String token = "Bearer " + config.getValue("jwt", String.class);
        System.out.println(token);
        return token;
    }
}
