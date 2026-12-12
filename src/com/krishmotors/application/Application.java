package com.krishmotors.application;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

import com.krishmotors.customer.Address;
import com.krishmotors.customer.Customer;
import com.krishmotors.dealership.Dealership;
import com.krishmotors.dealership.DealershipService;
import com.krishmotors.dealership.Salesperson;
import com.krishmotors.invoice.InvoiceService;
import com.krishmotors.pricing.PriceQuote;
import com.krishmotors.pricing.PricingService;
import com.krishmotors.sales.Sale;

public class Application {
  private Scanner scanner;
  private Dealership dealership;
  private DealershipService dealershipService;
  private PricingService pricingService;
  private InvoiceService invoiceService;
  private List<Customer> customers;
  private List<PriceQuote> quotes;
  private List<Sale> activeSales;
  private int quoteCounter;
  private int saleCounter;
  private int paymentCounter;
  private int invoiceCounter;

  public Application(){
    scanner = new Scanner(System.in);
    customers = new ArrayList<>();
    quotes = new ArrayList<>();
    activeSales = new ArrayList<>();
    quoteCounter = 1000;
    saleCounter = 1000;
    paymentCounter = 1000;
    invoiceCounter = 1000;
    seedData();
  }

  private String readText(String prompt){
    System.out.print(prompt);
    String input = scanner.nextLine().trim();
    return input;
  }

  private int readInt(String prompt){
    while(true){
      try{
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return Integer.parseInt(input);
      }catch(NumberFormatException e){
        System.out.println("Enter a valid number.");
      }
    }
  }

  private double readDouble(String prompt){
    while(true){
      try{
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return Double.parseDouble(input);
      }catch(NumberFormatException e){
        System.out.println("Enter a valid number.");
      }
    }
  }

  private void seedData(){
    Address address = new Address("street 3","Nathu Colony Chowk","Delhi","110093","India");
    this.dealership = new Dealership("D001","KG Motors",address);
    Salesperson person1 = new Salesperson("E001", "rohan", "rohan123@gmail.com", "8947893775");
    Salesperson person2 = new Salesperson("E002", "sunny", "sunny2003@gmail.com", "8929375775");
    dealership.addSalesperson(person1);
    dealership.addSalesperson(person2);
  }

  public void run(){}
}