package com.ms.hotel.services;

import com.ms.hotel.entities.Hotel;

import java.util.List;

public interface HotelService {

    Hotel createHotel(Hotel hotel);

    List<Hotel> findAll();

    Hotel findById(String id);


}
