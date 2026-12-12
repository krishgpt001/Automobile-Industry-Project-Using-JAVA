package com.krishmotors.vehicle;

import com.krishmotors.specification.VehicleSpecifications;

public class VehicleVariant {
  private String variantId ;
  private String variantName ;
  private String description ;
  private Powertrain powertrain ;
  private TransmissionType transmissionType ;
  private VehicleSpecifications specifications ;
  private VehicleModel model;
  private double basePrice ;
  
  // Constructor
  public VehicleVariant(String variantId, String variantName, String description, Powertrain powertrain, TransmissionType transmissionType, VehicleSpecifications specifications,VehicleModel model ,  double basePrice) {
    if(variantId == null || variantId.isBlank()){
      throw new IllegalArgumentException("Variant Id cannot be blank");
    }
    if(variantName == null || variantName.isBlank()){
      throw new IllegalArgumentException("Variant name cannot be blank");
    }
    if(powertrain == null){
      throw new IllegalArgumentException("Powertrain cannot be null");
    }
    if(transmissionType == null){
      throw new IllegalArgumentException("Transmission type cannot be null");
    }
    if(specifications == null){
      throw new IllegalArgumentException("Specifications cannot be null");
    }
    if(model == null){
      throw new IllegalArgumentException("Model cannot be null");
    }
    if(basePrice <= 0){
      throw new IllegalArgumentException("Base price must be greater than zero");
    }
    this.variantId = variantId;
    this.variantName = variantName;
    this.description = description;
    this.powertrain = powertrain;
    this.transmissionType = transmissionType;
    this.specifications = specifications;
    this.model = model;
    this.basePrice = basePrice;
  }

  // Getters
  public String getVariantId() {
    return variantId;
  }
  public String getVariantName() {
    return variantName;
  }
  public String getDescription() {
    return description;
  }
  public Powertrain getPowertrain() {
    return powertrain;
  }
  public TransmissionType getTransmissionType() {
    return transmissionType;
  }
  public VehicleSpecifications getSpecifications() {
    return specifications;
  }
  public VehicleModel getModel(){
    return model;
  }
  public double getBasePrice() {
    return basePrice;
  }
  
}
