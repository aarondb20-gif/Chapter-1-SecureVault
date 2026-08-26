package com.securevault.app;

import com.securevault.core.InvalidItemValueException;
import com.securevault.core.VaultItem;
import com.securevault.core.VaultManager;
import com.securevault.specialty.FragileItem;

public class Main {
    public static void main(String[] args) {
        VaultItem item1 = new VaultItem("normal item", 5, new InvalidItemValueException());
        VaultItem item2 = new VaultItem("wrong item", -5, new InvalidItemValueException());

        try {
            item1.getValue();
            System.out.println("Item 1: " + item1.getName() + " Price: $ " + item1.getValue());

        } catch (InvalidItemValueException e) {
            System.out.println("Invalid item value exception: " + e.getMessage());
        }

        try {
            item2.getValue();
            System.out.println("This line will not execute if an exception occurs.");

        } catch (InvalidItemValueException e) {
            System.out.println("Invalid item value exception: " + e.getMessage());
        }
        VaultItem[] items = {
                new VaultItem("wallet",20.0, new InvalidItemValueException()),
                new FragileItem("glass", 10.0, new InvalidItemValueException(), true),
                new VaultItem("ring",100.0, new InvalidItemValueException()),


        };
        
        VaultManager sort = new VaultManager(3);
        
         for (VaultItem item : items) {
             sort.selectionSort(VaultItem[]);
            
        }
        );
        

    }





}