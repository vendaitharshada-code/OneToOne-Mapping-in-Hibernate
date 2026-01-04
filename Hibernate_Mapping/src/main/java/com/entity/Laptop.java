package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Laptop {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
     int lapId;
     String lapName;
	 public Laptop() {
		
	 }
	 @Override
	public String toString() {
		return "Laptop [lapId=" + lapId + ", lapName=" + lapName + "]";
	}
	 public int getLapId() {
		return lapId;
	}
	 public void setLapId(int lapId) {
		 this.lapId = lapId;
	 }
	 public String getLapName() {
		 return lapName;
	 }
	 public void setLapName(String lapName) {
		 this.lapName = lapName;
	 }
	 public Laptop(int lapId, String lapName) {
		super();
		this.lapId = lapId;
		this.lapName = lapName;
	 }
      
}
