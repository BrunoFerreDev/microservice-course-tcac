package com.bdev.hotels_ms.service;

import com.bdev.hotels_ms.model.Hotel;

import java.util.List;

public interface HotelService {
    List<Hotel> getHotelsByCityId(Long cityId);
}
