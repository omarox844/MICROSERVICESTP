package ma.ws.jaxrs.controllers;

import java.net.URI;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.ws.jaxrs.entities.Compte;
import ma.ws.jaxrs.entities.TypeCompte;
import ma.ws.jaxrs.repositories.CompteRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Path("/comptes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
public class CompteRestJaxrsAPI {

    private final CompteRepository compteRepository;

    public CompteRestJaxrsAPI(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @GET
    public List<Compte> list() {
        return compteRepository.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getOne(@PathParam("id") Long id) {
        Optional<Compte> compte = compteRepository.findById(id);
        return compte.map(value -> Response.ok(value).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    public Response create(Compte compte) {
        if (compte.getType() == null) {
            compte.setType(TypeCompte.COURANT);
        }
        if (compte.getDateCreation() == null) {
            compte.setDateCreation(new Date());
        }
        Compte saved = compteRepository.save(compte);
        URI location = URI.create("/comptes/" + saved.getId());
        return Response.created(location).entity(saved).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Compte payload) {
        return compteRepository.findById(id)
                .map(existing -> {
                    existing.setSolde(payload.getSolde());
                    existing.setType(payload.getType());
                    existing.setDateCreation(payload.getDateCreation());
                    Compte saved = compteRepository.save(existing);
                    return Response.ok(saved).build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        if (!compteRepository.existsById(id)) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        compteRepository.deleteById(id);
        return Response.noContent().build();
    }
}
