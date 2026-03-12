package com.irctc.Entity;


import jakarta.persistence.*;

@Entity
public class Train {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String trainName;
private String source;
private String destination;
private String travelDate;
private int totalSeats;

}
