package nl.novi.cupoforiginapi.controller;

import nl.novi.cupoforiginapi.model.Recipe;
import nl.novi.cupoforiginapi.repository.RecipeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeRepository recipeRepository;

    public RecipeController(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    @PostMapping
    public Recipe createRecipe(@RequestBody Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    @GetMapping("/coffee/{coffeeId}")
    public List<Recipe> getRecipesByCoffee(@PathVariable Long coffeeId) {
        return recipeRepository.findByCoffeeId(coffeeId);
    }
}
