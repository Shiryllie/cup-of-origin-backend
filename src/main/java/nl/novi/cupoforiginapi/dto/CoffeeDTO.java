package nl.novi.cupoforiginapi.dto;

public record CoffeeDTO(
        Long id,
        String name,
        String description,
        RoasterDTO roaster,
        OriginDTO origin
) {}
