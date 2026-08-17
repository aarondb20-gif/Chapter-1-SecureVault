package com.securevault.core;

public class VaultItem {
    private String itemName;
    private double itemValue;

    public VaultItem(String name, double value){
        itemName = name;
        itemValue = value;

    }
    public String getName(){
        return this.itemName;
    }
    public double getValue(){
        return this.itemValue;

    }
    @Override
    public String toString(){
        return "Item: " + itemName + ", Value: " + itemValue;
    }
}
