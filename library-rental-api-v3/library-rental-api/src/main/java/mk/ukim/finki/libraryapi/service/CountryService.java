package mk.ukim.finki.libraryapi.service;

import java.util.List;
import mk.ukim.finki.libraryapi.model.domain.Country;

public interface CountryService {
    List<Country> findAll();
    Country findById(Long id);
}
