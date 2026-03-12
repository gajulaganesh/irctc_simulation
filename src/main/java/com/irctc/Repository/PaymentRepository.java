package com.irctc.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.irctc.Entity.PaymentDetails;

public interface PaymentRepository extends JpaRepository<PaymentDetails,Long>{

}
