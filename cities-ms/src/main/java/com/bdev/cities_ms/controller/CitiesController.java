package com.bdev.cities_ms.controller;

import com.bdev.cities_ms.dto.CityDTO;
import com.bdev.cities_ms.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/cities")
public class CitiesController {
    @Autowired
    private CityService cityService;

    @GetMapping(value = "/hotels")
    public CityDTO getCityAndHotels(@RequestParam String cityName, @RequestParam String country) {
        return cityService.getCitiesHotels(cityName, country);
    }
}
