package com.example.cafe_management_system.models;

public class Product {
    String productId;
    String productName;
    String productType;
    Double  stock;
    Double price;
    String status;
    String imagePath;

    public Product(String productName, Double price, String imagePath) {
        this.productName = productName;
        this.price = price;
        this.imagePath = imagePath;
    }

    public Product(String productId, String productName, String productType, Double stock, Double price, String status, String imagePath) {
        this.productId = productId;
        this.productName = productName;
        this.productType = productType;
        this.stock = stock;
        this.price = price;
        this.status = status;
        this.imagePath = imagePath;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public Double getStock() {
        return stock;
    }

    public void setStock(Double stock) {
        this.stock = stock;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }


    @Override
    public String toString() {
        return  productId  + productName + productType + stock + price + status + imagePath ;
    }
}
