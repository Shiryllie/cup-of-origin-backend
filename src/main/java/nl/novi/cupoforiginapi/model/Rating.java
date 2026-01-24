package nl.novi.cupoforiginapi.model;


import jakarta.persistence.*;

@Entity
@Table(name = "ratings")


public class Rating {
    @Id
    @GeneratedValue
    private Long id;
    @Column(nullable = false)
    private int score;
    private String comment;

    @JoinColumn(name = "coffee_id")
    @ManyToOne
    private Coffee coffee;

    @ManyToOne
    private User user;

    public Rating() {
    }

    public Rating(int score, Coffee coffee) {
        this.score = score;
        this.coffee = coffee;
    }
}
