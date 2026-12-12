package com.krishmotors.vehicle;

public class Powertrain {
  private String powertrainId ;
  private String powertrainName ;
  private int horsepower ;
  private int torque ;
  private FuelType fuelType ;

  // Constructor
  public Powertrain(String powertrainId, String powertrainName, int horsepower, int torque, FuelType fuelType){
    if(powertrainId == null || powertrainId.isBlank()){
      throw new IllegalArgumentException("Powertrain Id cannot be blank");
    }
    if(powertrainName == null || powertrainName.isBlank()){
      throw new IllegalArgumentException("Powertrain name cannot be blank");
    }
    if(horsepower <= 0){
      throw new IllegalArgumentException("Horsepower must be greater than zero");
    }
    if(torque <= 0){
      throw new IllegalArgumentException("Torque must be greater than zero");
    }
    if(fuelType == null){
      throw new IllegalArgumentException("Fuel type cannot be null");
    }
    this.powertrainId = powertrainId ;
    this.powertrainName = powertrainName ;
    this.horsepower = horsepower ;
    this.torque = torque ;
    this.fuelType = fuelType ;
  }

  // Getters
  public String getPowertrainId(){
    return this.powertrainId ;
  }
  public String getPowertrainName(){
    return this.powertrainName ;
  }
  public int getHorsepower(){
    return this.horsepower ;
  }
  public int getTorque(){
    return this.torque ;
  }
  public FuelType getFuelType(){
    return this.fuelType ;
  }

}
