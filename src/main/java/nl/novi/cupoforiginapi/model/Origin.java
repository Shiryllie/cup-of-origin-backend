package nl.novi.cupoforiginapi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "origins")
public class Origin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String country;
    private String region; // optioneel, bv. provincie of stad
    private String farm;   // optioneel, specifieke boerderij

    // Een origin kan meerdere koffies hebben
    @OneToMany(mappedBy = "origin")
    @JsonIgnore
    private List<Coffee> coffees;

    // Constructors
    public Origin() {
    }

    public Origin(String country, String region, String farm) {
        this.country = country;
        this.region = region;
        this.farm = farm;
    }

    // Getters en Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getFarm() {
        return farm;
    }

    public void setFarm(String farm) {
        this.farm = farm;
    }

    public List<Coffee> getCoffees() {
        return coffees;
    }

    public void setCoffees(List<Coffee> coffees) {
        this.coffees = coffees;
    }
}
