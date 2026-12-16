// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum AdCostType implements EnumParam<Integer>
{
    @SerializedName("0")
    PER_CLICKS(Integer.valueOf(0)), 
    @SerializedName("1")
    PER_IMPRESSIONS(Integer.valueOf(1)), 
    @SerializedName("2")
    PER_ACTIONS(Integer.valueOf(2)), 
    @SerializedName("3")
    PER_IMPRESSIONS_OPTIMIZED(Integer.valueOf(3));
    
    private final Integer value;
    
    private AdCostType(final Integer value) {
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
