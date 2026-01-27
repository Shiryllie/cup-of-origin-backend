package nl.novi.cupoforiginapi.service;

import nl.novi.cupoforiginapi.dto.RoasterDTO;
import nl.novi.cupoforiginapi.model.Roaster;
import nl.novi.cupoforiginapi.repository.RoasterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoasterService {

    private final RoasterRepository roasterRepository;

    public RoasterService(RoasterRepository roasterRepository) {
        this.roasterRepository = roasterRepository;
    }

    public List<RoasterDTO> getAllRoasters() {
        return roasterRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private RoasterDTO toDTO(Roaster roaster) {
        return new RoasterDTO(roaster.getId(), roaster.getName(), roaster.getLocation());
    }
}
