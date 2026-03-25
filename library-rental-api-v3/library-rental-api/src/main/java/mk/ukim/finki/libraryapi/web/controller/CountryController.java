package mk.ukim.finki.libraryapi.web.controller;

import java.util.List;
import mk.ukim.finki.libraryapi.model.dto.CountryDto;
import mk.ukim.finki.libraryapi.service.CountryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping
    public List<CountryDto> findAll() {
        return countryService.findAll().stream()
            .map(CountryDto::from)
            .toList();
    }
}
