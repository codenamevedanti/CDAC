package com.demo.beans;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("twowheelers")
public class TwoWheelers extends Vehicle{
       private String type;

	   public TwoWheelers() {
		super();
	   }

	   public TwoWheelers(String type) {
		super();
		this.type = type;
	   }
	   
	   

	   public TwoWheelers(int vid, String model, int yearOfManufacture, String type) {
		super(vid, model, yearOfManufacture);
		this.type = type;
	}

	   public String getType() {
		   return type;
	   }

	   public void setType(String type) {
		   this.type = type;
	   }

	   @Override
	   public String toString() {
		return "TwoWheelers [type=" + type + "]";
	   }
       
       
}
