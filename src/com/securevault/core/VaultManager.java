package com.securevault.core;

import java.util.Arrays;

public class VaultManager{
    protected int itemValue;

    public VaultManager(int itemValue){
        this.itemValue = itemValue;
    }



    public void selectionSort(VaultItem[] itemValue) {
        for (int i=0; i < itemValue.length; i++){
            int smallestIndex = i;
            for (int j = i + 1; j < itemValue.length; j++){
                if(itemValue[j] < itemValue[smallestIndex]){
                    smallestIndex = j;
                }
            }
            int tmp = itemValue[smallestIndex];
            itemValue[smallestIndex] = itemValue[i];
            itemValue[i] = tmp;
        }
        System.out.println(Arrays.toString(itemValue));
    }
}
