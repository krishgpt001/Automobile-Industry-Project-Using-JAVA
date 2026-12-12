package com.krishmotors.dealership;

import com.krishmotors.inventory.InventoryService;
import com.krishmotors.pricing.PricingService;
import com.krishmotors.sales.Sale;
import com.krishmotors.sales.SalesManager;

public class DealershipService {
  private Dealership dealership;
  private InventoryService inventoryService;
  private SalesManager salesManager;

  // Constructor
  public DealershipService(Dealership dealership, PricingService pricingService) {
    if(dealership == null){
      throw new IllegalArgumentException("Dealership cannot be null");
    }
    if(pricingService == null){
      throw new IllegalArgumentException("Pricing Service cannot be null");
    }
    this.dealership = dealership;
    this.inventoryService = new InventoryService(dealership.getInventory());
    this.salesManager = new SalesManager(inventoryService, pricingService);
  }

  // Getters
  public Dealership getDealership() {
    return dealership;
  }
  public InventoryService getInventoryService() {
    return inventoryService;
  }
  public SalesManager getSalesManager() {
    return salesManager;
  }

  // Methods
  public void assignSalespersonToSale(String employeeId, Sale sale){
    if(employeeId == null || employeeId.isBlank()){
      throw new IllegalArgumentException("Employee Id cannot be blank");
    }
    if(sale == null){
      throw new IllegalArgumentException("Sale cannot be null");
    }
    Salesperson salesperson = dealership.findSalesperson(employeeId)
        .orElseThrow(() -> new IllegalArgumentException("No salesperson found with this ID " + employeeId));
    salesperson.recordSale(sale);
  }
}
