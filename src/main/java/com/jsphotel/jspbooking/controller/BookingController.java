package com.jsphotel.jspbooking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @PostMapping("/hotel")
    public ResponseEntity<String> hotelBooking(){
        System.out.println("Hotel Booking Completed! ");
        return ResponseEntity.ok("Hotel Booking Confirmed");
    }


}
