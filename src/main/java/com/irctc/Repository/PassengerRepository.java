package com.irctc.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.irctc.Entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger,Long>{

}
