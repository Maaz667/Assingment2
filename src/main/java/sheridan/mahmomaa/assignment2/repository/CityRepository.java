package sheridan.mahmomaa.assignment2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import sheridan.mahmomaa.assignment2.model.City;

import java.util.List;

@RepositoryRestResource
public interface CityRepository extends JpaRepository<City, Long> {

    List<City> findByNameContainingIgnoreCase(String name);

    List<City> findByCountryContainingIgnoreCase(String country);

    List<City> findByPopulationGreaterThan(long population);

    List<City> findByPopulationLessThan(long population);

    List<City> findByPopulationBetween(long min, long max);
}

