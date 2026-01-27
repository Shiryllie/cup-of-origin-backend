package nl.novi.cupoforiginapi.controller;

import nl.novi.cupoforiginapi.model.Coffee;
import nl.novi.cupoforiginapi.repository.CoffeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffees")
public class CoffeeController {

    private final CoffeeRepository coffeeRepository;

    public CoffeeController(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    @GetMapping
    public List<Coffee> getAllCoffees() {
        return coffeeRepository.findAll();
    }

    @GetMapping("/{id}")
    public Coffee getCoffeeById(@PathVariable Long id) {
        return coffeeRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Coffee createCoffee(@RequestBody Coffee coffee) {
        return coffeeRepository.save(coffee);
    }

    @PutMapping("/{id}")
    public Coffee updateCoffee(@PathVariable Long id, @RequestBody Coffee coffeeDetails) {
        Coffee coffee = coffeeRepository.findById(id).orElse(null);
        if (coffee != null) {
            coffee.setName(coffeeDetails.getName());
            coffee.setDescription(coffeeDetails.getDescription());
            coffee.setRoaster(coffeeDetails.getRoaster());
            coffee.setOrigin(coffeeDetails.getOrigin());
            return coffeeRepository.save(coffee);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteCoffee(@PathVariable Long id) {
        coffeeRepository.deleteById(id);
    }
}