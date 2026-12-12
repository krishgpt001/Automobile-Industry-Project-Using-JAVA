package com.krishmotors.specification;

public class VehicleSpecifications {
  private Dimensions dimensions ;
  private Performance performance ;
  private SafetyFeatures safetyFeatures ;
  
  // Constructor
  public VehicleSpecifications(Dimensions dimensions, Performance performance, SafetyFeatures safetyFeatures) {
    if(dimensions == null){
      throw new IllegalArgumentException("Dimensions cannot be null");
    }
    if(performance == null){
      throw new IllegalArgumentException("Performance cannot be null");
    }
    if(safetyFeatures == null){
      throw new IllegalArgumentException("Safety features cannot be null");
    }
    this.dimensions = dimensions;
    this.performance = performance;
    this.safetyFeatures = safetyFeatures;
  }

  // Getters
  public Dimensions getDimensions() {
    return dimensions;
  }
  public Performance getPerformance() {
    return performance;
  }
  public SafetyFeatures getSafetyFeatures() {
    return safetyFeatures;
  }
}
