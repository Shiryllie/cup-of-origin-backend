package nl.novi.cupoforiginapi.repository;

import nl.novi.cupoforiginapi.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findByCoffeeId(Long coffeeId); // alle ratings bij een specifieke koffie
}
