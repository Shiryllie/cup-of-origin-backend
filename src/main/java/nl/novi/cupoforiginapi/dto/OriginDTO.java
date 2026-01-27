package nl.novi.cupoforiginapi.dto;

public record OriginDTO(
        Long id,
        String country,
        String region,
        String farm
) {}