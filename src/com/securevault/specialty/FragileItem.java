package com.securevault.specialty;


import com.securevault.core.InvalidItemValueException;
import com.securevault.core.VaultItem;

public class FragileItem extends VaultItem {


    private boolean isWrapped;

    public FragileItem(String itemName, double itemValue, InvalidItemValueException valueException, boolean isWrapped) {
        super(itemName, itemValue, valueException);


        this.isWrapped = isWrapped;
    }

    @Override
    public String toString(){
        return super.itemName + super.itemValue + isWrapped;
    }
}
