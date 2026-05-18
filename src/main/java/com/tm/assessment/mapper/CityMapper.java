package com.tm.assessment.mapper;

import com.tm.assessment.domain.City;
import com.tm.assessment.model.CityDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CityMapper {
    @Mapping(source = "country.id", target = "countryId")
    CityDTO toDto(City city);
}