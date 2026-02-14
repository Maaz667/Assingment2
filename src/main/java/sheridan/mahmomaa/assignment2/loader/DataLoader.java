package sheridan.mahmomaa.assignment2.loader;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sheridan.mahmomaa.assignment2.model.City;
import sheridan.mahmomaa.assignment2.repository.CityRepository;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final CityRepository repo;
    private final ObjectMapper mapper = new ObjectMapper();

    public DataLoader(CityRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) throws Exception {
        InputStream is = getClass().getResourceAsStream("/cities.json");
        if (is == null) {
            System.out.println("cities.json not found!");
            return;
        }
        List<City> cities = Arrays.asList(mapper.readValue(is, City[].class));
        repo.saveAll(cities);
        System.out.println("Loaded " + cities.size() + " cities");
    }
}

