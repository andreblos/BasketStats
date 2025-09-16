package com.inflowia.basketstats.repositories;

import java.util.List;
import java.util.Optional;

import com.inflowia.basketstats.entities.Team;

import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@RequestScoped
public class TeamRepository {
    @PersistenceContext EntityManager em;

    public List<Team> findAll(){
        return em.createQuery("SELECT t FROM Team t ORDER BY t.name", Team.class)
          .getResultList();
    }

    public Optional<Team> findById(Long id){
        return Optional.ofNullable(em.find(Team.class, id));
    }

    public void save(Team t){
        em.persist(t);
    }

}
