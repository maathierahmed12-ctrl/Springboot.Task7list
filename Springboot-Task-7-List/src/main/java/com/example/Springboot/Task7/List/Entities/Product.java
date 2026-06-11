package com.example.Springboot.Task7.List.Entities;

public class Product {

    private int productId;
    private String proudctName;
    private double price;

    public Product(int productId,String proudctName,double price){

        this.productId=productId;
        this.proudctName=proudctName;
        this.price=price;
    }
    public int getProudctId(){
        return productId;
    }
    public void setProductId() {
        this.productId = productId;

    }
    public String getProudctName(){
        return proudctName;
    }
    public void setProudctName() {
        this.proudctName=proudctName;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(){
        this.price=price;
    }
}
