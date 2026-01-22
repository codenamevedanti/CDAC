package com.demo.beans;

public class Movie {
   private String mnane;
   private int mid;
   private String language;
   private double collection;
   private long realaeseyr;
   public Movie() {
	super();
   }
   public Movie(String mnane, int mid, String language, double collection, long realaeseyr) {
	super();
	this.mnane = mnane;
	this.mid = mid;
	this.language = language;
	this.collection = collection;
	this.realaeseyr = realaeseyr;
   }
   public String getMnane() {
	return mnane;
   }
   public void setMnane(String mnane) {
	this.mnane = mnane;
   }
   public int getMid() {
	return mid;
   }
   public void setMid(int mid) {
	this.mid = mid;
   }
   public String getLanguage() {
	return language;
   }
   public void setLanguage(String language) {
	this.language = language;
   }
   public double getCollection() {
	return collection;
   }
   public void setCollection(double collection) {
	this.collection = collection;
   }
   public long getRealaeseyr() {
	return realaeseyr;
   }
   public void setRealaeseyr(long realaeseyr) {
	this.realaeseyr = realaeseyr;
   }
   @Override
   public String toString() {
	return "Movie [mnane=" + mnane + ", mid=" + mid + ", language=" + language + ", collection=" + collection
			+ ", realaeseyr=" + realaeseyr + "]";
   }
   
   
   
}
