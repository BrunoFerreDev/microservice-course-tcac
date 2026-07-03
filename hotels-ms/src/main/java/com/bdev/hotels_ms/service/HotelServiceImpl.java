package com.bdev.hotels_ms.service;

import com.bdev.hotels_ms.model.Hotel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {
    List<Hotel> hotelList = new ArrayList<>();

    @Override
    public List<Hotel> getHotelsByCityId(Long cityId) {
        List<Hotel> hotelsCityList = new ArrayList<>();
        this.loadHotels();
        for (Hotel h : hotelList) {
            if (h.getCityId().equals(cityId)) {
                hotelsCityList.add(h);
            }
        }
        return hotelsCityList;
    }

    public void loadHotels() {
        hotelList.add(new Hotel(1L, "Hotel 1", 4, 1L));
        hotelList.add(new Hotel(2L, "Hotel 2", 3, 1L));
        hotelList.add(new Hotel(3L, "Hotel 3", 5, 2L));
        hotelList.add(new Hotel(4L, "Hotel 4", 5, 2L));
        hotelList.add(new Hotel(5L, "Hotel 5", 4, 3L));
        hotelList.add(new Hotel(6L, "Hotel 6", 3, 3L));

    }
}
