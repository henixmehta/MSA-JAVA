/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import ejb.AutherBean;
import ejb.AutherBeanLocal;
import entity.AutherTable;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

/**
 *
 * @author Henil
 */
@RolesAllowed("chief")
@Path("/auth")
public class AuthService {

    @EJB
    AutherBeanLocal bean;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addAuth(@RequestBody AutherTable auth) {
        bean.addAuther(auth);
        return Response.ok().build();
    }

    @GET
    @Path("/getAuth")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllAuth() {
        List<AutherTable> auths = bean.getAllAuther();
        return Response.ok(auths).build();
    }
}
// ejb -> search -> api -> frontend interface -> servlet