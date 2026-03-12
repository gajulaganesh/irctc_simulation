package com.irctc.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.irctc.Entity.Booking;
import com.irctc.Service.BookingService;

@RestController
@RequestMapping("/booking")
@CrossOrigin
public class BookingController {

@Autowired
BookingService service;

@PostMapping("/book")
public Booking book(@RequestBody Booking booking){
return service.book(booking);
}

@PostMapping("/cancel/{id}")
public Booking cancel(@PathVariable Long id){
return service.cancel(id);
}

}
