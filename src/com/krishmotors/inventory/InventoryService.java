package com.krishmotors.inventory;

import com.krishmotors.exception.VehicleNotFoundException;
import com.krishmotors.exception.VehicleUnavailableException;
import com.krishmotors.vehicle.VehicleStatus;
import com.krishmotors.vehicle.VehicleCategory;
import java.util.List;

public class InventoryService {
  private Inventory inventory;

  // Constructor
  public InventoryService(Inventory inventory) {
    if(inventory == null){
      throw new IllegalArgumentException("Inventory cannot be null");
    }
    this.inventory = inventory;
  }

  // Methods
  public InventoryItem getInventoryItem(String vin) throws VehicleNotFoundException {
    return inventory.findItem(vin);
  }

  // AVAILABLE -> RESERVED
  public void reserveVehicle(String vin) throws VehicleNotFoundException,VehicleUnavailableException{
    InventoryItem item = inventory.findItem(vin);
    if(item.getVehicle().getStatus() != VehicleStatus.AVAILABLE){
      throw new VehicleUnavailableException("Vehicle "+vin+" is not available (current status: "+item.getVehicle().getStatus()+")");
    }
    item.getVehicle().changeStatus(VehicleStatus.RESERVED);
  }

  // RESERVED -> AVAILABLE (sale cancelled)
  public void releaseVehicle(String vin) throws VehicleNotFoundException,VehicleUnavailableException{
    InventoryItem item = inventory.findItem(vin);
    if(item.getVehicle().getStatus() != VehicleStatus.RESERVED){
      throw new VehicleUnavailableException("Vehicle "+vin+" is not reserved (current status: "+item.getVehicle().getStatus()+")");
    }
    item.getVehicle().changeStatus(VehicleStatus.AVAILABLE);
  }
  
  // RESERVED -> SOLD
  public void markAsSold(String vin) throws VehicleNotFoundException,VehicleUnavailableException{
    InventoryItem item = inventory.findItem(vin);
    if(item.getVehicle().getStatus() != VehicleStatus.RESERVED){
      throw new VehicleUnavailableException("Vehicle "+vin+" must be reserved before it can be sold (current status: "+item.getVehicle().getStatus()+")");
    }
    item.getVehicle().changeStatus(VehicleStatus.SOLD);
  }

  public List<InventoryItem> findAvailableVehicles(VehicleCategory category){
    if(category == null){
      throw new IllegalArgumentException("Category cannot be null");
    }
    return inventory.getItems().stream()
        .filter(i -> i.getVehicle().getStatus() == VehicleStatus.AVAILABLE
                  && i.getVehicle().getVariant().getModel().getCategory() == category)
        .toList();
  }
}
