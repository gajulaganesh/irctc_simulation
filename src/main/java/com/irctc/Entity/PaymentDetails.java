package com.irctc.Entity;

import jakarta.persistence.*;

@Entity
public class PaymentDetails {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String paymentType;
private String cardNumber;
private String upiId;

}