package com.irctc.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.irctc.Entity.Train;
import com.irctc.Service.TrainService;

@RestController
@RequestMapping("/train")
@CrossOrigin
public class TrainController {

@Autowired
TrainService service;

@GetMapping("/search")
public List<Train> search(
@RequestParam String source,
@RequestParam String destination,
@RequestParam String date){

return service.search(source,destination,date);

}

}
