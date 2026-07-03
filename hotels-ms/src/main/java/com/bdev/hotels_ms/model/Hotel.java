package com.bdev.hotels_ms.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Hotel {
    private Long hotelId;
    private String hotelName;
    private int stars;
    private Long cityId;

}
