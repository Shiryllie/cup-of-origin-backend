package nl.novi.cupoforiginapi.repository;

import nl.novi.cupoforiginapi.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByCoffeeId(Long coffeeId); // alle recepten bij een specifieke koffie
}
