package com.klef.soa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.soa.entity.City;

@Repository
public interface CityRepository extends JpaRepository<City, Long>
{
    // Find cities by name
    List<City> findByName(String name);

    // Find cities by type
    List<City> findByType(String type);
}