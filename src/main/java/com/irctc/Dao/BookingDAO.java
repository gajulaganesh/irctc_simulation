package com.irctc.Dao;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.irctc.Entity.Booking;
import com.irctc.Repository.BookingRepository;

@Repository
public class BookingDAO {

@Autowired
BookingRepository repo;

public Booking save(Booking booking){
return repo.save(booking);
}

public Booking find(Long id){
return repo.findById(id).get();
}

}
