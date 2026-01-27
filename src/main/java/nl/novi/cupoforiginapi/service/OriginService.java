package nl.novi.cupoforiginapi.service;

import nl.novi.cupoforiginapi.dto.OriginDTO;
import nl.novi.cupoforiginapi.model.Origin;
import nl.novi.cupoforiginapi.repository.OriginRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OriginService {

    private final OriginRepository originRepository;

    public OriginService(OriginRepository originRepository) {
        this.originRepository = originRepository;
    }

    public List<OriginDTO> getAllOrigins() {
        return originRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private OriginDTO toDTO(Origin origin) {
        return new OriginDTO(origin.getId(), origin.getCountry(), origin.getRegion(), origin.getFarm());
    }
}
