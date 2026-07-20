package com.secondhand.backend.init;

import com.secondhand.backend.entity.Category;
import com.secondhand.backend.entity.City;
import com.secondhand.backend.repository.CategoryRepository;
import com.secondhand.backend.repository.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SystemDataInitializer implements CommandLineRunner {

    private final CityRepository cityRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {
        seedCities();
        seedCategories();
    }

    private void seedCities() {
        List<String> cities = List.of("Abadan", "Ahvaz", "Andimeshk", "Arak",
                "Ardabil", "Bam", "Bandar Abbas", "Behbahan", "Birjand", "Bojnord",
                "Bushehr", "Chabahar", "Dezful", "Gorgan", "HAMEDAN", "Ilam", "Isfahan",
                "Jahrom", "Jiroft", "Karaj", "Kerman", "Kermanshah", "Khorramabad",
                "Mahabad", "Maragheh", "MASHHAD", "Neyshabur", "Orumiyeh", "Qazvin",
                "QOM", "Rasht", "Sabzevar", "Sahand", "Sanandaj", "Sari", "Semnan",
                "Shahr-e Kord", "Shiraz","SIRJAN", "Tabriz", "Tehran","VARAMIN", "Yazd",
                "Yasuj", "ZAHEDAN"
        );

        for (String cityName : cities) {
            if (!cityRepository.findByName(cityName).isPresent()) {
                City city = new City();
                city.setName(cityName);
                cityRepository.save(city);
            }
        }
    }

    private void seedCategories() {
        List<String> categories = List.of("Electronics", "Vehicles", "Furniture", "Real Estate", "Books", "Fashion");

        for (String catName : categories) {
            if (!categoryRepository.findByName(catName).isPresent()) {
                Category category = new Category();
                category.setName(catName);
                categoryRepository.save(category);
            }
        }
    }
}
