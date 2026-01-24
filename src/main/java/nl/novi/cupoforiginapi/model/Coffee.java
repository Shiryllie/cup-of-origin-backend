package nl.novi.cupoforiginapi.model;

import jakarta.persistence.*;



@Entity
@Table(name = "coffees")

public class Coffee {
    //name, roaster, origin, roast type,
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "coffeeName")
    private String coffeeName;
    @Column(name = "roaster")
    private String roaster;
    @Column(name = "origin")
    private String origin;
    @Column(name = "roastType")
    private String roastType;


    public Coffee() {
    }

    public Coffee(Long id, String coffeeName, String roaster, String origin, String roastType) {
        this.id = id;
        this.coffeeName = coffeeName;
        this.roaster = roaster;
        this.origin = origin;
        this.roastType = roastType;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoaster() {
        return roaster;
    }

    public void setRoaster(String roaster) {
        this.roaster = roaster;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getRoastType() {
        return roastType;
    }

    public void setRoastType(String roastType) {
        this.roastType = roastType;
    }
}

