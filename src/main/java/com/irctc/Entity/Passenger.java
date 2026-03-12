package com.irctc.Entity;

import jakarta.persistence.*;

@Entity
public class Passenger {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String name;
private int age;
private String gender;
private String berthPreference;

}
