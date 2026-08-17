package com.securevault.specialty;

import com.securevault.core.VaultItem;

public class FragileItem extends VaultItem {
    private boolean isWrapped;

    public FragileItem(String name, double value, boolean wrapped) {
        super(name, value);

        isWrapped = wrapped;
    }

    @Override
    public String toString(){
        return super.toString() + isWrapped;
    }
}
