package com.demo.beans;

import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

@Entity
@Table(name="vehicle")
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="vtype",discriminatorType=DiscriminatorType.STRING)
public class Vehicle {
	@Id
     private int vid;
     private String  model;
     private int yearOfManufacture;
	 
     public Vehicle() {
		super();
	 }

	 public Vehicle(int vid, String model, int yearOfManufacture) {
		super();
		this.vid = vid;
		this.model = model;
		this.yearOfManufacture = yearOfManufacture;
	 }

	 public int getVid() {
		 return vid;
	 }

	 public void setVid(int vid) {
		 this.vid = vid;
	 }

	 public String getModel() {
		 return model;
	 }

	 public void setModel(String model) {
		 this.model = model;
	 }

	 public int getYearOfManufacture() {
		 return yearOfManufacture;
	 }

	 public void setYearOfManufacture(int yearOfManufacture) {
		 this.yearOfManufacture = yearOfManufacture;
	 }

	 @Override
	 public String toString() {
		return "Vehicle [vid=" + vid + ", model=" + model + ", yearOfManufacture=" + yearOfManufacture + "]";
	 }
     
     
     
     
}
