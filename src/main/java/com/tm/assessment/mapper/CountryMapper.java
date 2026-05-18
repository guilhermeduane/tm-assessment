package com.tm.assessment.mapper;

import com.tm.assessment.domain.Country;
import com.tm.assessment.model.CountryDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    CountryDTO toDto(Country country);
}