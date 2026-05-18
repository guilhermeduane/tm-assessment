package com.tm.assessment.service;

import com.tm.assessment.mapper.CityMapper;
import com.tm.assessment.model.CityDTO;
import com.tm.assessment.repository.CityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CityService {

    private final CityRepository cityRepository;
    private final CityMapper cityMapper;

    public CityService(CityRepository cityRepository, CityMapper cityMapper) {
        this.cityRepository = cityRepository;
        this.cityMapper = cityMapper;
    }

    @Transactional(readOnly = true)
    public Optional<CityDTO> getCityById(Long id) {
        return cityRepository.findById(id).map(cityMapper::toDto);
    }
}