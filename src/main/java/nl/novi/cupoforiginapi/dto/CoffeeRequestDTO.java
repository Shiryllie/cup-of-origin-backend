package nl.novi.cupoforiginapi.dto;

public class CoffeeRequestDTO {

    private String name;
    private String description;
    private Long roasterId;
    private Long originId;

    public CoffeeRequestDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getRoasterId() { return roasterId; }
    public void setRoasterId(Long roasterId) { this.roasterId = roasterId; }

    public Long getOriginId() { return originId; }
    public void setOriginId(Long originId) { this.originId = originId; }
}
