package com.krishmotors.invoice;

import com.krishmotors.dealership.Dealership;
import com.krishmotors.dealership.Salesperson;
import com.krishmotors.exception.InsufficientPaymentException;
import com.krishmotors.sales.Sale;

public class InvoiceService {

  public Invoice generateInvoice(String invoiceId, Sale sale, Dealership dealership, Salesperson salesperson)
      throws InsufficientPaymentException {
    if(sale == null){
      throw new IllegalArgumentException("Sale cannot be null");
    }
    if(!sale.isFullyPaid()){
      throw new InsufficientPaymentException("Cannot issue invoice for an unpaid sale.",
          sale.getPriceBreakdown().getTotalPrice(), sale.getTotalPaid());
    }
    return new Invoice(invoiceId, sale, dealership, salesperson);
  }
}
