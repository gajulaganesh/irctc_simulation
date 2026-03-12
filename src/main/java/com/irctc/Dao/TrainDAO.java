package com.irctc.Dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.irctc.Entity.Train;
import com.irctc.Repository.TrainRepository;

@Repository
public class TrainDAO {

@Autowired
TrainRepository repo;

public Train save(Train train){
return repo.save(train);
}

public List<Train> search(String source,String dest,String date){
return repo.findBySourceAndDestinationAndTravelDate(source,dest,date);
}

}
