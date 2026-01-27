package nl.novi.cupoforiginapi.repository;

import nl.novi.cupoforiginapi.model.Roaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoasterRepository extends JpaRepository<Roaster, Long> {
    Roaster findByName(String name);
}
