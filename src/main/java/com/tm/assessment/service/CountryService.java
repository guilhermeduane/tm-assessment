package com.tm.assessment.service;

import com.tm.assessment.domain.City;
import com.tm.assessment.mapper.CityMapper;
import com.tm.assessment.mapper.CountryMapper;
import com.tm.assessment.model.CityDTO;
import com.tm.assessment.model.CityPagedResponse;
import com.tm.assessment.model.CountryDTO;
import com.tm.assessment.repository.CityRepository;
import com.tm.assessment.repository.CountryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CountryService {

    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;
    private final CountryMapper countryMapper;
    private final CityMapper cityMapper;

    public CountryService(CountryRepository countryRepository,
                          CityRepository cityRepository,
                          CountryMapper countryMapper,
                          CityMapper cityMapper) {
        this.countryRepository = countryRepository;
        this.cityRepository = cityRepository;
        this.countryMapper = countryMapper;
        this.cityMapper = cityMapper;
    }

    @Transactional(readOnly = true)
    public List<CountryDTO> getAllCountries() {
        return countryRepository.findAll().stream()
                .map(countryMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public CityPagedResponse getCitiesByCountry(Long countryId, Integer page, Integer size) {

        if (!countryRepository.existsById(countryId)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND, "Country not found"
            );
        }

        int currentPage = (page != null) ? page : 0;
        int currentSize = (size != null) ? size : 10;

        Page<City> cityPage = cityRepository.findByCountryId(countryId, PageRequest.of(currentPage, currentSize));

        List<CityDTO> dtos = cityPage.getContent().stream()
                .map(cityMapper::toDto)
                .toList();

        CityPagedResponse response = new CityPagedResponse();
        response.setContent(dtos);
        response.setNumber(cityPage.getNumber());
        response.setSize(cityPage.getSize());
        response.setTotalElements((int) cityPage.getTotalElements());
        response.setTotalPages(cityPage.getTotalPages());

        return response;
    }
}