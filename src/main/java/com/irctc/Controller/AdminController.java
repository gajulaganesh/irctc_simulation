package com.irctc.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.irctc.Entity.Train;
import com.irctc.Service.TrainService;

@RestController
@RequestMapping("/admin")
public class AdminController {

@Autowired
TrainService service;

@PostMapping("/addTrain")
public Train addTrain(@RequestBody Train train){
return service.addTrain(train);
}

}