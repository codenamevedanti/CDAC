package com.demo.beans;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("fourwheelers")
public class FourWheelers extends Vehicle{
	public FourWheelers(int seatingCapacity) {
		super();
		this.seatingCapacity = seatingCapacity;
	}

	private int seatingCapacity;

	public FourWheelers() {
		super();
	}

	

	public int getSeatingCapacity() {
		return seatingCapacity;
	}

	public void setSeatingCapacity(int seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}

	
	
	public FourWheelers(int vid, String model, int yearOfManufacture, int seatingCapacity) {
		super(vid, model, yearOfManufacture);
		this.seatingCapacity = seatingCapacity;
	}



	@Override
	public String toString() {
		return "FourWheelers [seatingCapacity=" + seatingCapacity + "]";
	}
	
	
}
