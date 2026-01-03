/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interface;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 *
 * @author Henil
 */
@RegisterRestClient(baseUri = "http://localhost:8085/MSAApp/rest/example")
public interface ClientInterface {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String get();
}
