package com.bdev.cities_ms.service;

import com.bdev.cities_ms.dto.CityDTO;

public interface CityService {
    CityDTO getCitiesHotels(String cityName,String country);
}
