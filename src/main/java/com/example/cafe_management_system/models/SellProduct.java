package com.example.cafe_management_system.models;

import java.time.LocalDate;

public class SellProduct {
    private int orderId;
    private String CustomerNumber;
    private double total;
    private LocalDate date;
    private String cashier;

    public SellProduct(int orderId, String customerNumber, double total, LocalDate date, String cashier) {
        this.orderId = orderId;
        CustomerNumber = customerNumber;
        this.total = total;
        this.date = date;
        this.cashier = cashier;
    }

    public SellProduct(String customerNumber, double total, LocalDate date, String cashier) {
        CustomerNumber = customerNumber;
        this.total = total;
        this.date = date;
        this.cashier = cashier;

    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerNumber() {
        return CustomerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        CustomerNumber = customerNumber;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getCashier() {
        return cashier;
    }

    public void setCashier(String cashier) {
        this.cashier = cashier;
    }
}
