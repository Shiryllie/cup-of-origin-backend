package nl.novi.cupoforiginapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "recipes")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column
    private String brewMethod;

    @Column(length = 1000)
    private String description;

    // hoeveel gram koffie, water, brewtime etc kun je later toevoegen
    private Integer coffeeGrams;
    private Integer waterMl;
    private Integer brewTimeSeconds;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Relatie naar de koffie die in dit recept gebruikt wordt
    @ManyToOne
    @JoinColumn(name = "coffee_id")
    private Coffee coffee;

    // Constructors
    public Recipe() {
    }

    public Recipe(String name,String brewMethod, String description, Integer coffeeGrams, Integer waterMl, Integer brewTimeSeconds, User user, Coffee coffee) {
        this.name = name;
        this.brewMethod = brewMethod;
        this.description = description;
        this.coffeeGrams = coffeeGrams;
        this.waterMl = waterMl;
        this.brewTimeSeconds = brewTimeSeconds;
        this.user = user;
        this.coffee = coffee;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCoffeeGrams() {
        return coffeeGrams;
    }

    public void setCoffeeGrams(Integer coffeeGrams) {
        this.coffeeGrams = coffeeGrams;
    }

    public Integer getWaterMl() {
        return waterMl;
    }

    public void setWaterMl(Integer waterMl) {
        this.waterMl = waterMl;
    }

    public Integer getBrewTimeSeconds() {
        return brewTimeSeconds;
    }

    public void setBrewTimeSeconds(Integer brewTimeSeconds) {
        this.brewTimeSeconds = brewTimeSeconds;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Coffee getCoffee() {
        return coffee;
    }

    public void setCoffee(Coffee coffee) {
        this.coffee = coffee;
    }
}