package com.bdev.hotels_ms.controller;

import com.bdev.hotels_ms.model.Hotel;
import com.bdev.hotels_ms.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelsController {
    @Autowired
    private HotelService hotelService;

    @GetMapping(value = "/{cityId}")
    public List<Hotel> getHotelsByCityId(@PathVariable Long cityId) {
        System.out.println("Fetching hotels for cityId: " + cityId);
        return hotelService.getHotelsByCityId(cityId);
    }
}
