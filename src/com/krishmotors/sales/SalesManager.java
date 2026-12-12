package com.krishmotors.sales;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.krishmotors.inventory.InventoryService;
import com.krishmotors.pricing.PricingService;
import com.krishmotors.pricing.PriceBreakdown;
import com.krishmotors.pricing.PriceQuote;
import com.krishmotors.vehicle.Vehicle;
import com.krishmotors.payment.Payment;
import com.krishmotors.payment.PaymentStatus;
import com.krishmotors.exception.InsufficientPaymentException;
import com.krishmotors.exception.InvalidPriceException;
import com.krishmotors.exception.QuoteExpiredException;
import com.krishmotors.exception.VehicleNotFoundException;
import com.krishmotors.exception.VehicleUnavailableException;

public class SalesManager {
  private InventoryService inventoryService;
  private PricingService pricingService;
  private List<Sale> completedSales;

  // Constructor
  public SalesManager(InventoryService inventoryService, PricingService pricingService) {
    if(inventoryService == null){
      throw new IllegalArgumentException("Inventory Service cannot be null");
    }
    if(pricingService == null){
      throw new IllegalArgumentException("Pricing Service cannot be null");
    }
    this.inventoryService = inventoryService;
    this.pricingService = pricingService;
    completedSales = new ArrayList<>();
  }

  // Getters
  public List<Sale> getCompletedSales(){
    return Collections.unmodifiableList(completedSales);
  }

  // Methods
  public Sale initiateSale(String vin, PriceQuote quote, String saleId)
      throws VehicleNotFoundException, VehicleUnavailableException, InvalidPriceException, QuoteExpiredException {
    if(vin == null || vin.isBlank()){
      throw new IllegalArgumentException("VIN cannot be blank");
    }
    if(quote == null){
      throw new IllegalArgumentException("Quote cannot be null");
    }
    if(saleId == null || saleId.isBlank()){
      throw new IllegalArgumentException("Sale Id cannot be blank");
    }
    if(quote.isExpired()){
      throw new QuoteExpiredException("Quote "+quote.getQuoteId()+" expired on "+quote.getValidUntil());
    }

    Vehicle vehicle = inventoryService.getInventoryItem(vin).getVehicle();
    if(!vehicle.getVariant().getVariantId().equals(quote.getVariant().getVariantId())){
      throw new IllegalArgumentException("Quote is for a different variant than vehicle "+vin);
    }

    // Do everything that can fail BEFORE reserving, so a failure never leaves a vehicle stuck as RESERVED
    PriceBreakdown breakdown = pricingService.generateBreakdown(quote);
    inventoryService.reserveVehicle(vin);
    return new Sale(saleId, quote.getCustomer(), vehicle, breakdown);
  }

  public void recordPayment(Sale sale, Payment payment){
    if(sale == null){
      throw new IllegalArgumentException("Sale cannot be null");
    }
    if(completedSales.contains(sale)){
      throw new IllegalStateException("Sale "+sale.getSaleId()+" is already completed");
    }
    sale.addPayment(payment);
  }

  public void completeSale(Sale sale)
      throws InsufficientPaymentException, VehicleNotFoundException, VehicleUnavailableException {
    if(sale == null){
      throw new IllegalArgumentException("Sale cannot be null");
    }
    if(completedSales.contains(sale)){
      throw new IllegalStateException("Sale "+sale.getSaleId()+" is already completed");
    }
    if(!sale.isFullyPaid()){
      throw new InsufficientPaymentException("Complete the full payment first.",
          sale.getPriceBreakdown().getTotalPrice(), sale.getTotalPaid());
    }
    inventoryService.markAsSold(sale.getVehicle().getVin());
    completedSales.add(sale);
  }

  // Cancels a sale that is not completed: frees the vehicle and reverses/fails its payments
  public void cancelSale(Sale sale) throws VehicleNotFoundException, VehicleUnavailableException {
    if(sale == null){
      throw new IllegalArgumentException("Sale cannot be null");
    }
    if(completedSales.contains(sale)){
      throw new IllegalStateException("A completed sale cannot be cancelled");
    }
    inventoryService.releaseVehicle(sale.getVehicle().getVin());
    for(Payment payment : sale.getPayments()){
      if(payment.getStatus() == PaymentStatus.COMPLETED){
        payment.markRefunded();
      }
      else if(payment.getStatus() == PaymentStatus.PENDING){
        payment.markFailed();
      }
    }
  }
}
