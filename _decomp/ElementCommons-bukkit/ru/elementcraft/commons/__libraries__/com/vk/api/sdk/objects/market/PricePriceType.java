// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PricePriceType implements EnumParam<Integer>
{
    @SerializedName("0")
    EXACT(Integer.valueOf(0)), 
    @SerializedName("2")
    RANGE(Integer.valueOf(2)), 
    @SerializedName("3")
    BY_AGREEMENT(Integer.valueOf(3));
    
    private final Integer value;
    
    private PricePriceType(final Integer value) {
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
