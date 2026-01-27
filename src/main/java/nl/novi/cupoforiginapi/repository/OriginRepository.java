package nl.novi.cupoforiginapi.repository;

import nl.novi.cupoforiginapi.model.Origin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OriginRepository extends JpaRepository<Origin, Long> {
    Origin findByCountryAndRegion(String country, String region);
}