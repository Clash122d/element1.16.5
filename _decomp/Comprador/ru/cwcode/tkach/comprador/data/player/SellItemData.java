// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.data.player;

import lombok.Generated;

public class SellItemData
{
    int sold;
    boolean autoSellEnabled;
    
    public void addSold(final int amount) {
        this.sold += amount;
    }
    
    @Generated
    public void setSold(final int sold) {
        this.sold = sold;
    }
    
    @Generated
    public void setAutoSellEnabled(final boolean autoSellEnabled) {
        this.autoSellEnabled = autoSellEnabled;
    }
    
    @Generated
    public int getSold() {
        return this.sold;
    }
    
    @Generated
    public boolean isAutoSellEnabled() {
        return this.autoSellEnabled;
    }
    
    @Generated
    public SellItemData(final int sold, final boolean autoSellEnabled) {
        this.sold = 0;
        this.autoSellEnabled = false;
        this.sold = sold;
        this.autoSellEnabled = autoSellEnabled;
    }
    
    @Generated
    public SellItemData() {
        this.sold = 0;
        this.autoSellEnabled = false;
    }
}
