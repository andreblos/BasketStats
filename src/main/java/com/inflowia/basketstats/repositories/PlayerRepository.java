package com.inflowia.basketstats.repositories;

import java.util.List;
import java.util.Optional;

import com.inflowia.basketstats.entities.Player;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@ApplicationScoped
public class PlayerRepository {

    @PersistenceContext(unitName = "basketPU")
    EntityManager em;

    public List<Player> findAll(){
        return em.createQuery("SELECT p FROM Player p ORDER BY p.id", Player.class)
          .getResultList();
    }

    public Optional<Player> findById(Long id){
        Player p = em.find(Player.class, id);
        return Optional.ofNullable(p);
    }

    public List<Player> findByTeamId(Long teamId){
        return em.createQuery("SELECT P FROM Player P WHERE p.team.id = :teamId ORDER BY p.id",
        Player.class)
        .setParameter("teamId", teamId)
        .getResultList();
    }

    public Player save(Player player){
        if(player.getId() == null){
            em.persist(player);
            return player;
        } else {
            return em.merge(player);
        }
    }

}
