// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum MarketItemAvailability implements EnumParam<Integer>
{
    @SerializedName("0")
    AVAILABLE(Integer.valueOf(0)), 
    @SerializedName("1")
    REMOVED(Integer.valueOf(1)), 
    @SerializedName("2")
    UNAVAILABLE(Integer.valueOf(2));
    
    private final Integer value;
    
    private MarketItemAvailability(final Integer value) {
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
