package com.example.storemanagement.models;
public class Order {
    public int id,quantity; public String productName; public double total;
    public Order(int id,String name,int quantity,double total){this.id=id;this.productName=name;this.quantity=quantity;this.total=total;}
}