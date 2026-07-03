package com.bdev.cities_ms.repo;

import com.bdev.cities_ms.dto.HotelDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "hotels-ms")
public interface HotelApi {
    @GetMapping("/hotels/{cityId}")
    List<HotelDTO> getHotelsByCityId(@PathVariable Long cityId);
}