package com.klef.soa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.entity.City;
import com.klef.soa.repository.CityRepository;

@Service
public class CityServiceImpl implements CityService
{
    @Autowired
    private CityRepository repo;

    @Override
    public City addCity(City city)
    {
        return repo.save(city);
    }

    @Override
    public List<City> displayAllCities()
    {
        return repo.findAll();
    }

    @Override
    public City updateCity(City city)
    {
        Optional<City> optional = repo.findById(city.getCityId());

        if(optional.isPresent())
        {
            City c = optional.get();

            c.setName(city.getName());
            c.setType(city.getType());
            c.setStatus(city.getStatus());
            c.setLocation(city.getLocation());

            return repo.save(c);
        }

        return null;
    }

    @Override
    public City displayCityById(Long id)
    {
        return repo.findById(id).orElse(null);
    }

    @Override
    public String deleteCity(Long id)
    {
        boolean status = repo.existsById(id);

        if(status)
        {
            repo.deleteById(id);
            return "City Deleted Successfully";
        }

        return "City ID Not Found";
    }

    @Override
    public List<City> displayByName(String name)
    {
        return repo.findByName(name);
    }

    @Override
    public List<City> displayByType(String type)
    {
        return repo.findByType(type);
    }
}

