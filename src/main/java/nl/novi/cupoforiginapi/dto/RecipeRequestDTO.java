package nl.novi.cupoforiginapi.dto;

public class RecipeRequestDTO {

    private String brewMethod;
    private Integer grindSize;
    private Integer dose;
    private Integer water;
    private Integer time;
    private Long coffeeId;

    public RecipeRequestDTO() {}

    public String getBrewMethod() { return brewMethod; }
    public void setBrewMethod(String brewMethod) { this.brewMethod = brewMethod; }

    public Integer getGrindSize() { return grindSize; }
    public void setGrindSize(Integer grindSize) { this.grindSize = grindSize; }

    public Integer getDose() { return dose; }
    public void setDose(Integer dose) { this.dose = dose; }

    public Integer getWater() { return water; }
    public void setWater(Integer water) { this.water = water; }

    public Integer getTime() { return time; }
    public void setTime(Integer time) { this.time = time; }

    public Long getCoffeeId() { return coffeeId; }
    public void setCoffeeId(Long coffeeId) { this.coffeeId = coffeeId; }
}
