package com.nfsystems.core.model;

import java.util.Objects;

public class Product {
    private String name;
    private String partNumber;
    private String customerPartNumber;
    private String vendor;
    private double price;
    private int unitOfPurchaseQuantity;
    private int unitOfTakeQuantity;

    public Product(String name, String partNumber, String customerPartNumber, String vendor, double price, int unitOfPurchaseQuantity, int unitOfTakeQuantity) {
        this.name = name;
        this.partNumber = partNumber;
        this.customerPartNumber = customerPartNumber;
        this.vendor = vendor;
        this.price = price;
        this.unitOfPurchaseQuantity = unitOfPurchaseQuantity;
        this.unitOfTakeQuantity = unitOfTakeQuantity;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPartNumber() { return partNumber; }
    public void setPartNumber(String partNumber) { this.partNumber = partNumber; }

    public String getCustomerPartNumber() { return customerPartNumber; }
    public void setCustomerPartNumber(String customerPartNumber) { this.customerPartNumber = customerPartNumber; }

    public String getVendor() { return vendor; }
    public void setVendor(String vendor) { this.vendor = vendor; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getUnitOfPurchaseQuantity() { return unitOfPurchaseQuantity; }
    public void setUnitOfPurchaseQuantity(int unitOfPurchaseQuantity) { this.unitOfPurchaseQuantity = unitOfPurchaseQuantity; }

    public int getUnitOfTakeQuantity() { return unitOfTakeQuantity; }
    public void setUnitOfTakeQuantity(int unitOfTakeQuantity) { this.unitOfTakeQuantity = unitOfTakeQuantity; }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", partNumber='" + partNumber + '\'' +
                ", customerPartNumber='" + customerPartNumber + '\'' +
                ", vendor='" + vendor + '\'' +
                ", price=" + price +
                ", unitOfPurchaseQuantity=" + unitOfPurchaseQuantity +
                ", unitOfTakeQuantity=" + unitOfTakeQuantity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product that = (Product) o;
        return Objects.equals(partNumber, that.partNumber); // Compare based on a unique identifier like partNumber
    }

    @Override
    public int hashCode() {
        return Objects.hash(partNumber);
    }
}
