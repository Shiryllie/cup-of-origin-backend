package nl.novi.cupoforiginapi.controller;

import nl.novi.cupoforiginapi.model.Origin;
import nl.novi.cupoforiginapi.repository.OriginRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/origins")
public class OriginController {

    private final OriginRepository originRepository;

    public OriginController(OriginRepository originRepository) {
        this.originRepository = originRepository;
    }

    @GetMapping
    public List<Origin> getAllOrigins() {
        return originRepository.findAll();
    }

    @PostMapping
    public Origin createOrigin(@RequestBody Origin origin) {
        return originRepository.save(origin);
    }
}