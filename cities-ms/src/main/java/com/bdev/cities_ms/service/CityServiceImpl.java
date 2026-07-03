package com.bdev.cities_ms.service;

import com.bdev.cities_ms.dto.CityDTO;
import com.bdev.cities_ms.model.City;
import com.bdev.cities_ms.repo.HotelApi;
import com.netflix.discovery.converters.Auto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CityServiceImpl implements CityService {
    @Autowired
    private HotelApi hotelApi;
    List<City> cities = new ArrayList<>();

    @Override
    @CircuitBreaker(name = "hotels-ms", fallbackMethod = "getCitiesHotelsFallback")
    @Retry(name = "hotels-ms")
    public CityDTO getCitiesHotels(String cityName, String country) {
        City city = this.findCity(cityName, country);
        CityDTO cityDTO = new CityDTO();
        assert city != null;
        cityDTO.setCityId(city.getCityId());
        cityDTO.setCityName(city.getCityName());
        cityDTO.setCountry(city.getCountry());
        cityDTO.setContinent(city.getContinent());
        cityDTO.setState(city.getState());
        cityDTO.setHotels(hotelApi.getHotelsByCityId(city.getCityId()));
        return cityDTO;
    }

    private City findCity(String cityName, String country) {
        this.loadCities();
        for (City city : cities) {
            if (city.getCityName().equals(cityName)) {
                if (city.getCountry().equals(country)) {
                    return city;
                }
            }
        }
        return null;
    }

    public void loadCities() {
        cities.add(new City(1L, "New York", "USA", "New York", "Brooklyn"));
        cities.add(new City(2L, "Los Angeles", "USA", "Los Angeles", "Hollywood"));
        cities.add(new City(3L, "Chicago", "USA", "Chicago", "Lincoln Park"));
        cities.add(new City(4L, "Houston", "USA", "Houston", "Midtown"));
        cities.add(new City(5L, "Phoenix", "USA", "Phoenix", "Chandler"));
        cities.add(new City(6L, "Philadelphia", "USA", "Philadelphia", "Center City"));
        cities.add(new City(7L, "San Antonio", "USA", "San Antonio", "Downtown"));
        cities.add(new City(8L, "San Diego", "USA", "San Diego", "Kensington"));
        cities.add(new City(9L, "Dallas", "USA", "Dallas", "Deep Ellum"));
        cities.add(new City(10L, "San Jose", "USA", "San Jose", "Downtown"));
    }

    public CityDTO getCitiesHotelsFallback(String cityName, String country, Throwable t) {
        return new CityDTO(9999L, cityName, "Fallback Country", country, "Fallback State", new ArrayList<>());
    }

    public void createException() {
        throw new IllegalArgumentException("Exception from CityServiceImpl");
    }
}