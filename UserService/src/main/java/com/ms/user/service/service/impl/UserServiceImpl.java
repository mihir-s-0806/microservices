package com.ms.user.service.service.impl;

import com.ms.user.service.entities.Hotel;
import com.ms.user.service.entities.Rating;
import com.ms.user.service.entities.User;
import com.ms.user.service.exceptions.ResourseNotFound;
import com.ms.user.service.repositories.UserRepository;
import com.ms.user.service.service.UserService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RestTemplate restTemplate;

    @Override
    public User save(User user) {
        String randomUserId=UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String UserId) {
        User user= userRepository.findById(UserId).orElseThrow(()-> new ResourseNotFound("User with id is not found on server : "+UserId));

        var ratingOfUser = restTemplate.getForObject("http://localhost:8083/ratings/users/"+user.getUserId(), ArrayList.class);



       List<Rating> ratingOfHotel=(List<Rating>) ratingOfUser.stream().map(obj->{
            LinkedHashMap map= (LinkedHashMap) obj;
            Rating rating =new Rating();

            rating.setRatingId((String) map.get("ratingId"));
            rating.setUserId((String) map.get("userId"));
            rating.setHotelId((String) map.get("hotelId"));
            rating.setFeedback((String) map.get("feedback"));
            rating.setRating((String) map.get("rating"));

           ResponseEntity<Hotel> ratingofHotel=restTemplate.getForEntity(
             "http://localhost:8082/hotels/"+rating.getHotelId(), Hotel.class
           );

           Hotel hotel= ratingofHotel.getBody();
           rating.setHotel(hotel);
           return rating;

        }).collect(Collectors.toList());




        user.setRating(ratingOfHotel);

        return user;
    }
}
