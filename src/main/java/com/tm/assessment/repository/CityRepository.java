package com.tm.assessment.repository;

import com.tm.assessment.domain.City;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {
    Page<City> findByCountryId(Long countryId, Pageable pageable);
}