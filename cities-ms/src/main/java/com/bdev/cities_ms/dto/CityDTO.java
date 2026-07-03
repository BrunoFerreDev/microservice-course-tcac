package com.bdev.cities_ms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CityDTO {
    private Long cityId;
    private String cityName, continent, country, state;
    private List<HotelDTO> hotels;
}
