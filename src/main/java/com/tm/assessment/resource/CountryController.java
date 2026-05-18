package com.tm.assessment.resource;

import com.tm.assessment.api.CountriesApi;
import com.tm.assessment.model.CityPagedResponse;
import com.tm.assessment.model.CountryDTO;
import com.tm.assessment.service.CountryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CountryController implements CountriesApi {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @Override
    public ResponseEntity<List<CountryDTO>> getAllCountries() {
        return ResponseEntity.ok(countryService.getAllCountries());
    }

    @Override
    public ResponseEntity<CityPagedResponse> getCitiesByCountry(Long countryId, Integer page, Integer size) {
        return ResponseEntity.ok(countryService.getCitiesByCountry(countryId, page, size));
    }
}