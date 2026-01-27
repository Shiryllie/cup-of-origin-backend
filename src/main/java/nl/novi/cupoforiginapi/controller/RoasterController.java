package nl.novi.cupoforiginapi.controller;

import nl.novi.cupoforiginapi.model.Roaster;
import nl.novi.cupoforiginapi.repository.RoasterRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roasters")
public class RoasterController {

    private final RoasterRepository roasterRepository;

    public RoasterController(RoasterRepository roasterRepository) {
        this.roasterRepository = roasterRepository;
    }

    @GetMapping
    public List<Roaster> getAllRoasters() {
        return roasterRepository.findAll();
    }

    @PostMapping
    public Roaster createRoaster(@RequestBody Roaster roaster) {
        return roasterRepository.save(roaster);
    }
}