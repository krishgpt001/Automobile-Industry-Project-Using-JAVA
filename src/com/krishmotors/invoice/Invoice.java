package com.krishmotors.invoice;

import java.time.LocalDate;

import com.krishmotors.customer.Address;
import com.krishmotors.dealership.Dealership;
import com.krishmotors.dealership.Salesperson;
import com.krishmotors.pricing.PriceBreakdown;
import com.krishmotors.sales.Sale;

public class Invoice {
  private String invoiceId;
  private Sale sale;
  private Dealership dealership;
  private Salesperson salesperson;
  private LocalDate issuedOn;

  // Constructor
  public Invoice(String invoiceId, Sale sale, Dealership dealership, Salesperson salesperson) {
    if(invoiceId == null || invoiceId.isBlank()){
      throw new IllegalArgumentException("Invoice Id cannot be blank");
    }
    if(sale == null){
      throw new IllegalArgumentException("Sale cannot be null");
    }
    if(dealership == null){
      throw new IllegalArgumentException("Dealership cannot be null");
    }
    if(salesperson == null){
      throw new IllegalArgumentException("Salesperson cannot be null");
    }
    this.invoiceId = invoiceId;
    this.sale = sale;
    this.dealership = dealership;
    this.salesperson = salesperson;
    this.issuedOn = LocalDate.now();
  }

  // Getters
  public String getInvoiceId() {
    return invoiceId;
  }
  public Sale getSale() {
    return sale;
  }
  public Dealership getDealership() {
    return dealership;
  }
  public Salesperson getSalesperson() {
    return salesperson;
  }
  public LocalDate getIssuedOn() {
    return issuedOn;
  }

  // Methods
  private String money(double amount){
    return String.format("%.2f", amount);
  }

  public String generateInvoiceText(){
    PriceBreakdown b = sale.getPriceBreakdown();
    Address a = dealership.getAddress();
    StringBuilder sb = new StringBuilder();

    sb.append("=============== INVOICE ===============\n");
    sb.append("Invoice No   : ").append(invoiceId).append("\n");
    sb.append("Issued On    : ").append(issuedOn).append("\n");
    sb.append("Sale ID      : ").append(sale.getSaleId()).append("\n\n");

    sb.append("Dealership   : ").append(dealership.getName()).append("\n");
    sb.append("Address      : ").append(a.getStreet()).append(", ").append(a.getCity()).append(", ")
      .append(a.getState()).append(" - ").append(a.getPostalCode()).append(", ").append(a.getCountry()).append("\n");
    sb.append("Salesperson  : ").append(salesperson.getName()).append("\n\n");

    sb.append("Customer     : ").append(sale.getCustomer().getName()).append("\n");
    sb.append("Vehicle      : ").append(sale.getVehicle().getVariant().getModel().getModelName())
      .append(" ").append(sale.getVehicle().getVariant().getVariantName()).append("\n");
    sb.append("VIN          : ").append(sale.getVehicle().getVin()).append("\n");
    sb.append("Color        : ").append(sale.getVehicle().getColor()).append("\n\n");

    sb.append("--------------- PRICE ---------------\n");
    sb.append("Base Price           : ").append(money(b.getBasePrice())).append("\n");
    sb.append("Accessories          : ").append(money(b.getAccessoriesTotal())).append("\n");
    sb.append("Discounts            : -").append(money(b.getDiscountTotal())).append("\n");
    sb.append("Taxable Amount       : ").append(money(b.getTaxableAmount())).append("\n");
    sb.append("GST                  : ").append(money(b.getGst())).append("\n");
    sb.append("Registration Fees    : ").append(money(b.getRegistrationFees())).append("\n");
    sb.append("Insurance            : ").append(money(b.getInsurance())).append("\n");
    sb.append("TOTAL                : ").append(money(b.getTotalPrice())).append("\n");
    sb.append("Total Paid           : ").append(money(sale.getTotalPaid())).append("\n");
    sb.append("=======================================\n");

    return sb.toString();
  }
}
