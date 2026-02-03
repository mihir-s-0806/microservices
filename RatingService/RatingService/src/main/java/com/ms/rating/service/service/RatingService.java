package com.ms.rating.service.service;

import com.ms.rating.service.entities.Rating;

import java.util.List;

public interface RatingService {

    Rating createRating(Rating rating);

    List<Rating> getAllRatings();

    List<Rating> getUserById(String userId);

    List<Rating> getRatingByHotelId(String hotelId);

}
