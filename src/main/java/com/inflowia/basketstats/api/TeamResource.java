package com.inflowia.basketstats.api;

import java.util.List;

import com.inflowia.basketstats.entities.Team;

import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

@Path("/teams")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class TeamResource {
    @PersistenceContext EntityManager em;

    @GET
    public List<Team> list(){
        return em.createQuery("select t from Team order by t.name", Team.class).getResultList();
    }

    @POST 
    @Transactional
    public Response create(Team t, @Context UriInfo uri){
        em.persist(t);
        var location = uri.getAbsolutePathBuilder()
                        .path(String.valueOf(t.getId())).build();
        return Response.created(location).entity(t).build();
    }
    

}
