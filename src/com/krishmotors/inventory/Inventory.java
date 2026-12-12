package com.krishmotors.inventory;

import com.krishmotors.exception.VehicleNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventory {
  private List<InventoryItem> items;

  // Constructor
  public Inventory(){
    items = new ArrayList<>();
  }

  // Methods
  public void addItem(InventoryItem item){
    if(item == null){
      throw new IllegalArgumentException("Inventory item cannot be null");
    }
    String vin = item.getVehicle().getVin();
    boolean alreadyExists = this.items.stream().anyMatch(i -> i.getVehicle().getVin().equals(vin));
    if(alreadyExists){
      throw new IllegalArgumentException("Vehicle with vin "+vin+" is already in inventory");
    }
    this.items.add(item);
  }

  public void removeItem(String vin) throws VehicleNotFoundException {
    InventoryItem item = findItem(vin);
    this.items.remove(item);
  }
  
  public InventoryItem findItem(String vin) throws VehicleNotFoundException{
    if(vin == null || vin.isBlank()){
      throw new IllegalArgumentException("VIN cannot be blank");
    }
    return this.items.stream()
        .filter(i -> i.getVehicle().getVin().equals(vin))
        .findFirst()
        .orElseThrow(() -> new VehicleNotFoundException("Vehicle having vin "+vin+" not found"));
  }

  public List<InventoryItem> getItems(){
    return Collections.unmodifiableList(this.items);
  }

}
