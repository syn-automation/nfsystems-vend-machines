package com.nfsystems.core.model;

import java.util.Objects;

public class InventoryItem
{
    private String location;
    private String productName;
    private String partNumber;
    private int currentQuantity;
    private int restockQuantity;
    private int minimum;
    private int maximum;
    private String customerNumber;
    private int primaryQuantity;
    private int secondaryQuantity;

    public InventoryItem(String location, String productName, String partNumber, int currentQuantity, int restockQuantity, int minimum, int maximum, String customerNumber, int primaryQuantity, int secondaryQuantity)
    {
        this.location = location;
        this.productName = productName;
        this.partNumber = partNumber;
        this.currentQuantity = currentQuantity;
        this.restockQuantity = restockQuantity;
        this.minimum = minimum;
        this.maximum = maximum;
        this.customerNumber = customerNumber;
        this.primaryQuantity = primaryQuantity;
        this.secondaryQuantity = secondaryQuantity;
    }

    public String getLocation() {
        return location;
    }

    public String getPrimaryLocation()
    {
        String[] locations = this.location.split(",", 2);
        return locations[0];
    }

    public String getSecondaryLocation()
    {
        String[] locations = this.location.split(",", 2);
        return (locations.length > 1) ? locations[1] : null;
    }

    public void setLocation(String primaryLocation, String secondaryLocation) {
        if (secondaryLocation == null || secondaryLocation.isEmpty()) {
            this.location = primaryLocation;
        }
        else {
            this.location = primaryLocation + "," + secondaryLocation;
        }
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) { this.productName = productName; }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) { this.partNumber = partNumber;}

    public int getCurrentQuantity() {
        return currentQuantity;
    }

    public void setCurrentQuantity(int currentQuantity) { this.currentQuantity = currentQuantity; }

    public int getPrimaryQuantity()
    {
        return primaryQuantity;
    }

    public void setPrimaryQuantity(int primaryQuantity) { this.primaryQuantity = primaryQuantity; }

    public int getSecondaryQuantity()
    {
        return secondaryQuantity;
    }

    public void setSecondaryQuantity(int secondaryQuantity) { this.secondaryQuantity = secondaryQuantity; }

    public int getRestockQuantity() {
        return restockQuantity;
    }

    public void setRestockQuantity(int restockQuantity) { this.restockQuantity = restockQuantity; }

    public int getMinimum() {
        return minimum;
    }

    public void setMinimum(int minimum) { this.minimum = minimum; }

    public int getMaximum() {
        return maximum;
    }

    public void setMaximum(int maximum) { this.maximum = maximum; }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) { this.customerNumber = customerNumber; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InventoryItem that = (InventoryItem) o;
        return Objects.equals(partNumber, that.partNumber); // Compare based on a unique identifier like partNumber
    }

    @Override
    public int hashCode() {
        return Objects.hash(partNumber);
    }
}



