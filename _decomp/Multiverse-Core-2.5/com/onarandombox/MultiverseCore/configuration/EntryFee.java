// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.configuration;

import java.util.Map;
import me.main__.util.SerializationConfig.Property;
import org.bukkit.configuration.serialization.SerializableAs;
import me.main__.util.SerializationConfig.SerializationConfig;

@SerializableAs("MVEntryFee")
public class EntryFee extends SerializationConfig
{
    @Property
    private double amount;
    @Property
    private int currency;
    
    public EntryFee() {
    }
    
    public EntryFee(final Map<String, Object> values) {
        super(values);
    }
    
    @Override
    protected void setDefaults() {
        this.amount = 0.0;
        this.currency = -1;
    }
    
    public double getAmount() {
        return this.amount;
    }
    
    public int getCurrency() {
        return this.currency;
    }
    
    public void setAmount(final double amount) {
        this.amount = amount;
    }
    
    public void setCurrency(final int currency) {
        this.currency = currency;
    }
}
