package com.krishmotors.vehicle;

public class Vehicle {
  private String vin ;
  private VehicleVariant variant ;
  private String color ;
  private int manufacturingYear ;
  private VehicleStatus status ;
  
  // Constructor
  public Vehicle(String vin, VehicleVariant variant, String color, int manufacturingYear, VehicleStatus status) {
    if(vin == null || vin.isBlank()){
      throw new IllegalArgumentException("VIN cannot be blank");
    }
    if(variant == null){
      throw new IllegalArgumentException("Variant cannot be null");
    }
    if(color == null || color.isBlank()){
      throw new IllegalArgumentException("Color cannot be blank");
    }
    if(manufacturingYear < 1886 || manufacturingYear > java.time.Year.now().getValue()){
      throw new IllegalArgumentException("Manufacturing year is not valid");
    }
    if(status == null){
      throw new IllegalArgumentException("Status cannot be null");
    }
    this.vin = vin;
    this.variant = variant;
    this.color = color;
    this.manufacturingYear = manufacturingYear;
    this.status = status;
  }

  // Getters
  public String getVin() {
    return vin;
  }
  public VehicleVariant getVariant() {
    return variant;
  }
  public String getColor() {
    return color;
  }
  public int getManufacturingYear() {
    return manufacturingYear;
  }
  public VehicleStatus getStatus() {
    return status;
  }

  // Method
  public void changeStatus(VehicleStatus status){
    if(status == null){
      throw new IllegalArgumentException("Status cannot be null");
    }
    this.status = status ;
  }
}
