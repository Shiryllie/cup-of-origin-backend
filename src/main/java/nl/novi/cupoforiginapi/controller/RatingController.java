package nl.novi.cupoforiginapi.controller;

import nl.novi.cupoforiginapi.model.Rating;
import nl.novi.cupoforiginapi.repository.RatingRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    private final RatingRepository ratingRepository;

    public RatingController(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    @GetMapping
    public List<Rating> getAllRatings() {
        return ratingRepository.findAll();
    }

    @PostMapping
    public Rating createRating(@RequestBody Rating rating) {
        return ratingRepository.save(rating);
    }

    @GetMapping("/coffee/{coffeeId}")
    public List<Rating> getRatingsByCoffee(@PathVariable Long coffeeId) {
        return ratingRepository.findByCoffeeId(coffeeId);
    }
}
