package com.krishmotors.vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class VehicleModel {
  private String modelId ;
  private String modelName ;
  private String description ;
  private VehicleCategory category ;
  private List<VehicleVariant> variants ;

  // Constructor 
  public VehicleModel(String modelId,String modelName,String description,VehicleCategory category){
    if(modelId == null || modelId.isBlank()){
      throw new IllegalArgumentException("Model Id cannot be blank");
    }
    if(modelName == null || modelName.isBlank()){
      throw new IllegalArgumentException("Model name cannot be blank");
    }
    if(category == null){
      throw new IllegalArgumentException("Category cannot be null");
    }
    this.modelId = modelId ;
    this.modelName = modelName ;
    this.description = description ;
    this.category = category ;
    this.variants = new ArrayList<>() ;
  }

  // Getters
  public String getModelId(){
    return this.modelId ;
  }
  public String getModelName(){
    return this.modelName ;
  }
  public String getDescription(){
    return this.description ;
  }
  public VehicleCategory getCategory(){
    return this.category ;
  }
  public List<VehicleVariant> getVariants(){ 
    return Collections.unmodifiableList(variants) ;
  }

  // Methods
  public void addVariant(VehicleVariant variant){
    if(variant == null){
      throw new IllegalArgumentException("Variant cannot be null");
    }
    if(variant.getModel() != this){
      throw new IllegalArgumentException("Variant belongs to a different model");
    }
    if(findVariant(variant.getVariantId()).isPresent()){
      throw new IllegalArgumentException("Variant with ID "+variant.getVariantId()+" already exists");
    }
    this.variants.add(variant) ;
  }

  public void removeVariant(String variantId){
    VehicleVariant variant = this.variants.stream().filter(v -> v.getVariantId().equals(variantId)).findFirst().orElse(null);
    if(variant != null){
      this.variants.remove(variant) ;
    }
  }

  public Optional<VehicleVariant> findVariant(String variantId){
    return this.variants.stream().filter(variant -> variant.getVariantId().equals(variantId)).findFirst() ;
  }
  
}
