package com.irctc.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.irctc.Dao.BookingDAO;
import com.irctc.Entity.Booking;

@Service
public class BookingService {

@Autowired
BookingDAO dao;

public Booking book(Booking booking){

booking.setStatus("CONFIRMED");

return dao.save(booking);
}

public Booking cancel(Long id){

Booking booking=dao.find(id);

booking.setStatus("CANCELLED");

return dao.save(booking);

}

}


