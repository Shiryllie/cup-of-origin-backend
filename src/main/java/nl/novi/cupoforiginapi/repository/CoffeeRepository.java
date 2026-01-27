package nl.novi.cupoforiginapi.repository;

import nl.novi.cupoforiginapi.model.Coffee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoffeeRepository extends JpaRepository<Coffee, Long> {
    List<Coffee> findByNameContainingIgnoreCase(String name); // Zo kun je zoeken op naam
}
