// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PricePriceUnit implements EnumParam<Integer>
{
    @SerializedName("0")
    ITEM(Integer.valueOf(0)), 
    @SerializedName("2")
    HOUR(Integer.valueOf(2)), 
    @SerializedName("3")
    M3(Integer.valueOf(3)), 
    @SerializedName("4")
    M2(Integer.valueOf(4));
    
    private final Integer value;
    
    private PricePriceUnit(final Integer value) {
        this.value = value;
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toString().toLowerCase();
    }
}
