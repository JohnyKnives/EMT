package mk.ukim.finki.libraryapi.service.impl;

import java.util.List;
import mk.ukim.finki.libraryapi.model.domain.Country;
import mk.ukim.finki.libraryapi.model.exception.ResourceNotFoundException;
import mk.ukim.finki.libraryapi.repository.CountryRepository;
import mk.ukim.finki.libraryapi.service.CountryService;
import org.springframework.stereotype.Service;

@Service
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;

    public CountryServiceImpl(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public List<Country> findAll() {
        return countryRepository.findAll();
    }

    @Override
    public Country findById(Long id) {
        return countryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Country with id " + id + " was not found"));
    }
}
