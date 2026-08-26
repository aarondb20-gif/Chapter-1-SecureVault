package com.securevault.core;

public class VaultItem {
    protected String itemName;
    protected double itemValue;
    protected InvalidItemValueException valueException;


    public VaultItem(String itemName, double itemValue, InvalidItemValueException valueException){
        this.itemName = itemName;
        this.itemValue = itemValue;
        this.valueException = valueException;

    }


    public String getName(){

        return itemName;
    }
    public double getValue() throws InvalidItemValueException{
        if (itemValue < 0) {
            throw new InvalidItemValueException();
        }else {
            return itemValue;
        }

    }

    @Override
    public String toString(){
        return "Item: " + itemName + ", Value: " + itemValue;
    }
}
