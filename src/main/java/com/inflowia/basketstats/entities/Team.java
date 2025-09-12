package com.inflowia.basketstats.entities;

import java.util.HashSet;
import java.util.Set;
import java.util.Objects;
import jakarta.persistence.*;


@Entity @Table (name = "teams")
public class Team {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String city;
    private String conference;
    private String coach;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Player> roster = new HashSet<>();

    public Team() { }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getConference() {
        return conference;
    }

    public void setConference(String conference) {
        this.conference = conference;
    }

    public String getCoach() {
        return coach;
    }

    public void setCoach(String coach) {
        this.coach = coach;
    }

    public Set<Player> getRoster() {
        return roster;
    }

    public void setRoster(Set<Player> roster) {
        this.roster = roster;
    }

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Team))
            return false;
        Team other = (Team) obj;
        return Objects.equals(id, other.id);
    }
}
