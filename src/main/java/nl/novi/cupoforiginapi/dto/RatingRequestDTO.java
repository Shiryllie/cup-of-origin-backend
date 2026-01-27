package nl.novi.cupoforiginapi.dto;

public class RatingRequestDTO {

    private Integer score;
    private String comment;
    private Long coffeeId;

    public RatingRequestDTO() {}

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public Long getCoffeeId() { return coffeeId; }
    public void setCoffeeId(Long coffeeId) { this.coffeeId = coffeeId; }
}
