package com.irctc.Repository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.irctc.Entity.Train;

public interface TrainRepository extends JpaRepository<Train,Long>{

List<Train> findBySourceAndDestinationAndTravelDate(
String source,
String destination,
String travelDate);

}
