package com.irctc.Entity;

import jakarta.persistence.*;

@Entity
public class Booking {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private Long userId;
private Long trainId;
private String travelClass;
private String quota;
private String status;

public Long getId() {
return id;
}

public Long getUserId() {
return userId;
}

public void setUserId(Long userId) {
this.userId = userId;
}

public Long getTrainId() {
return trainId;
}

public void setTrainId(Long trainId) {
this.trainId = trainId;
}

public String getTravelClass() {
return travelClass;
}

public void setTravelClass(String travelClass) {
this.travelClass = travelClass;
}

public String getQuota() {
return quota;
}

public void setQuota(String quota) {
this.quota = quota;
}

public String getStatus() {
return status;
}

public void setStatus(String status) {
this.status = status;
}

}
