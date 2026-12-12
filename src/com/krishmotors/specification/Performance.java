package com.krishmotors.specification;

public class Performance {
  private double topSpeed ;
  private double zeroToHundred ;
  private double mileage ;
  
  // Constructor
  public Performance(double topSpeed, double zeroToHundred, double mileage) {
    if(topSpeed <= 0){
      throw new IllegalArgumentException("Top speed must be greater than zero");
    }
    if(zeroToHundred <= 0){
      throw new IllegalArgumentException("0-100 time must be greater than zero");
    }
    if(mileage < 0){
      throw new IllegalArgumentException("Mileage cannot be negative");
    }
    this.topSpeed = topSpeed;
    this.zeroToHundred = zeroToHundred;
    this.mileage = mileage;
  }

  // Getters
  public double getTopSpeed() {
    return topSpeed;
  }
  public double getZeroToHundred() {
    return zeroToHundred;
  }
  public double getMileage() {
    return mileage;
  } 
}
