package com.inflowia.basketstats.api;

import com.inflowia.basketstats.api.dto.PlayerRequest;
import com.inflowia.basketstats.entities.Player;
import com.inflowia.basketstats.entities.Team;
import com.inflowia.basketstats.entities.enums.Position;
import com.inflowia.basketstats.repositories.PlayerRepository;
import com.inflowia.basketstats.repositories.TeamRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.core.Context;
import java.net.URI;
import java.util.Arrays;
import java.util.List;


@Path("/palyers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PlayerResource {

    @Inject
    PlayerRepository players;

    @Inject
    TeamRepository teams;

    @GET
    public List<Player> listAll(){
        return players.findAll();
    }

    @POST
    @Transactional
    public Response create(PlayerRequest req, @Context UriInfo uriInfo){
        if (req == null || req.teamId == null){
            throw new BadRequestException("Team is required");
        }

        Team team = teams.findById(req.teamId)
            .orElseThrow(() -> new NotFoundException("Team not found" + req.teamId));

        Player p =new Player();
        p.setName(req.name);

        if (req.position != null && !req.position.isBlank()){
            try{
                Position pos = Position.valueOf(req.position.trim().toUpperCase());
                p.setPosition(pos);
            } catch (IllegalArgumentException ex){
                throw new BadRequestException(
                    "Inavalid position, use one of these values: " + Arrays.toString(Position.values())
                );
            }
        }
        if (req.number != null){
            p.setNumber(req.number);
        }

        p.setTeam(team);
        players.save(p);

        URI location = uriInfo.getAbsolutePathBuilder().path(String.valueOf(p.getId())).build();
        return Response.created(location).entity(p).build();
    }

    @GET
    @Path("/id")
    public Player findOne(@PathParam("id") Long id){
        return players.findById(id)
            .orElseThrow(() -> new NotFoundException("Player not found" + id));
    }

}
