package nl.novi.cupoforiginapi.service;

import nl.novi.cupoforiginapi.dto.CoffeeDTO;
import nl.novi.cupoforiginapi.dto.CoffeeRequestDTO;
import nl.novi.cupoforiginapi.dto.RoasterDTO;
import nl.novi.cupoforiginapi.dto.OriginDTO;
import nl.novi.cupoforiginapi.model.Coffee;
import nl.novi.cupoforiginapi.model.Roaster;
import nl.novi.cupoforiginapi.model.Origin;
import nl.novi.cupoforiginapi.repository.CoffeeRepository;
import nl.novi.cupoforiginapi.repository.RoasterRepository;
import nl.novi.cupoforiginapi.repository.OriginRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeService {

    private final CoffeeRepository coffeeRepository;
    private final RoasterRepository roasterRepository;
    private final OriginRepository originRepository;

    public CoffeeService(CoffeeRepository coffeeRepository,
                         RoasterRepository roasterRepository,
                         OriginRepository originRepository) {
        this.coffeeRepository = coffeeRepository;
        this.roasterRepository = roasterRepository;
        this.originRepository = originRepository;
    }

    public List<CoffeeDTO> getAllCoffees() {
        return coffeeRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public CoffeeDTO createCoffee(CoffeeRequestDTO request) {
        Roaster roaster = roasterRepository.findById(request.getRoasterId())
                .orElseThrow(() -> new IllegalArgumentException("Roaster not found"));
        Origin origin = originRepository.findById(request.getOriginId())
                .orElseThrow(() -> new IllegalArgumentException("Origin not found"));

        Coffee coffee = new Coffee(
                request.getName(),
                roaster,
                origin,
                request.getDescription()
        );

        coffeeRepository.save(coffee);
        return toDTO(coffee);
    }

    private CoffeeDTO toDTO(Coffee coffee) {
        RoasterDTO roasterDTO = new RoasterDTO(
                coffee.getRoaster().getId(),
                coffee.getRoaster().getName(),
                coffee.getRoaster().getLocation()
        );
        OriginDTO originDTO = new OriginDTO(
                coffee.getOrigin().getId(),
                coffee.getOrigin().getCountry(),
                coffee.getOrigin().getRegion(),
                coffee.getOrigin().getFarm()
        );

        return new CoffeeDTO(
                coffee.getId(),
                coffee.getName(),
                coffee.getDescription(),
                roasterDTO,
                originDTO
        );
    }
}
