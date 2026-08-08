package com.klef.soa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.entity.City;
import com.klef.soa.service.CityService;

@RestController
@RequestMapping("/city")
public class CityController
{
    @Autowired
    private CityService service;

    public CityController(CityService service)
    {
        this.service = service;
    }

    @GetMapping("/")
    public String test()
    {
        return "City Project";
    }

    @PostMapping("/add")
    public ResponseEntity<City> addCity(@RequestBody City city)
    {
        City c = service.addCity(city);
        return ResponseEntity.status(HttpStatus.CREATED).body(c);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<City>> displayAllCities()
    {
        List<City> cities = service.displayAllCities();
        return ResponseEntity.ok(cities);
    }

    @GetMapping("/display/{id}")
    public ResponseEntity<?> displayCityById(@PathVariable Long id)
    {
        City city = service.displayCityById(id);

        if(city != null)
        {
            return ResponseEntity.ok(city);
        }
        else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("City ID Not Found");
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateCity(@RequestBody City city)
    {
        City c = service.updateCity(city);

        if(c != null)
            return ResponseEntity.ok(c);

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("City ID Not Found");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCity(@PathVariable Long id)
    {
        String message = service.deleteCity(id);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/displaybyname/{name}")
    public ResponseEntity<List<City>> displayByName(@PathVariable String name)
    {
        List<City> cities = service.displayByName(name);
        return ResponseEntity.ok(cities);
    }

    @GetMapping("/displaybytype/{type}")
    public ResponseEntity<List<City>> displayByType(@PathVariable String type)
    {
        List<City> cities = service.displayByType(type);
        return ResponseEntity.ok(cities);
    }
}
