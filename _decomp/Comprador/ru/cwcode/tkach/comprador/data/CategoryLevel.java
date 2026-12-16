// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.data;

import lombok.Generated;

public class CategoryLevel
{
    int stacksToUpgrade;
    int maxStacksForItem;
    double multiplier;
    
    public CategoryLevel() {
        this.stacksToUpgrade = 10;
        this.maxStacksForItem = 5;
        this.multiplier = 1.0;
    }
    
    @Generated
    public int getStacksToUpgrade() {
        return this.stacksToUpgrade;
    }
    
    @Generated
    public int getMaxStacksForItem() {
        return this.maxStacksForItem;
    }
    
    @Generated
    public double getMultiplier() {
        return this.multiplier;
    }
}
