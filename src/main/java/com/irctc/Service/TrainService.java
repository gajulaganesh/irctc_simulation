package com.irctc.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.irctc.Dao.TrainDAO;
import com.irctc.Entity.Train;


@Service
public class TrainService {

@Autowired
TrainDAO dao;

public List<Train> search(String source,String dest,String date){
return dao.search(source,dest,date);
}

public Train addTrain(Train train){
return dao.save(train);
}

}
