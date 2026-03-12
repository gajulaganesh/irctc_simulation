package com.irctc.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.irctc.Entity.Booking;

public interface BookingRepository extends JpaRepository<Booking,Long>{

}
