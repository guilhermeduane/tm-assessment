package com.tm.assessment.resource;

import com.tm.assessment.api.CitiesApi;
import com.tm.assessment.model.CityDTO;
import com.tm.assessment.service.CityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CityController implements CitiesApi {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @Override
    public ResponseEntity<CityDTO> getCityById(Long cityId) {
        return cityService.getCityById(cityId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}