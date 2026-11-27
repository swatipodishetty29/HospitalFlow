package com.hospitalflow.bed;
import jakarta.persistence.*;
@Entity @Table(name="beds")
public class Bed {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true,nullable=false) private String bedNumber;
 @Column(nullable=false) private String type;
 @Column(nullable=false) private boolean occupied;
 protected Bed() {}
 public Bed(String bedNumber,String type) { this.bedNumber=bedNumber; this.type=type; this.occupied=false; }
 public Long getId(){return id;} public String getBedNumber(){return bedNumber;} public String getType(){return type;} public boolean isOccupied(){return occupied;} public void setOccupied(boolean occupied){this.occupied=occupied;}
}
