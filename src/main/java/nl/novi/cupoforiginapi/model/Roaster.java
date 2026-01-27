package nl.novi.cupoforiginapi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "roasters")
public class Roaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location; // optioneel, bv. stad of land

    // Een roaster kan meerdere koffies hebben
    @OneToMany(mappedBy = "roaster", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Coffee> coffees;

    // Constructors
    public Roaster() {
    }

    public Roaster(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // Getters en Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<Coffee> getCoffees() {
        return coffees;
    }

    public void setCoffees(List<Coffee> coffees) {
        this.coffees = coffees;
    }
}
