package ma.ws.jaxrs.config;

import ma.ws.jaxrs.controllers.CompteRestJaxrsAPI;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfig {

    @Bean
    public ResourceConfig resourceConfig() {
        ResourceConfig jerseyServlet = new ResourceConfig();
        jerseyServlet.register(CompteRestJaxrsAPI.class);
        return jerseyServlet;
    }
}
