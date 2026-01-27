package nl.novi.cupoforiginapi.dto;

public record RecipeDTO(
        Long id,
        String brewMethod,
        Integer grindSize,
        Integer dose,
        Integer water,
        Integer time
) {}