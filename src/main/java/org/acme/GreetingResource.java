package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Path("greeting")
@ApplicationScoped
public class GreetingResource {

    private static final Logger log = LoggerFactory.getLogger(GreetingResource.class);

    @Inject
    @ConfigProperty(name = "greeting.name", defaultValue = "Tom")
    private String name;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String sayHello() {
        log.info("Welcome our new guest {}", name);
        return Json.createObjectBuilder().add("greetings", name).build().toString();
    }
}