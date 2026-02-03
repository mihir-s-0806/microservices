package com.ms.rating.service.controllers;

import com.ms.rating.service.entities.Rating;
import com.ms.rating.service.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping
    public ResponseEntity<Rating> createRatings(@RequestBody Rating rating)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(ratingService.createRating(rating));
    }

    @GetMapping
    public ResponseEntity<List<Rating>> getAllRatings(){
        return ResponseEntity.ok(ratingService.getAllRatings());
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<Rating>> getratingByUserId(@PathVariable String userId){

//        ratingService.getUserById(userId);
        return ResponseEntity.ok(ratingService.getUserById(userId));
    }

    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getratingByHotelId(@PathVariable String hotelId){

//        ratingService.getUserById(userId);
        return ResponseEntity.ok(ratingService.getRatingByHotelId(hotelId));
    }


}
