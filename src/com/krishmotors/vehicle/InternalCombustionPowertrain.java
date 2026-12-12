package com.krishmotors.vehicle;

public class InternalCombustionPowertrain extends Powertrain {
  private int displacement ;
  private int cylinderCount ;
  
  // Constructor
  public InternalCombustionPowertrain(String powertrainId, String powertrainName, int horsepower, int torque, FuelType fuelType, int displacement, int cylinderCount) {
    super(powertrainId ,powertrainName ,horsepower ,torque ,fuelType);
    if(displacement <= 0){
      throw new IllegalArgumentException("Displacement must be greater than zero");
    }
    if(cylinderCount <= 0){
      throw new IllegalArgumentException("Cylinder count must be greater than zero");
    }
    this.displacement = displacement;
    this.cylinderCount = cylinderCount;
  }

  // Getters
  public int getDisplacement() {
    return displacement;
  }
  public int getCylinderCount() {
    return cylinderCount;
  }
}
