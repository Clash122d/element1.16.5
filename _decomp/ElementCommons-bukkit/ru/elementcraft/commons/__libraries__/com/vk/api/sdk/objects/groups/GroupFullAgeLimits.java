// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupFullAgeLimits implements EnumParam<Integer>
{
    @SerializedName("1")
    NO(Integer.valueOf(1)), 
    @SerializedName("2")
    OVER_16(Integer.valueOf(2)), 
    @SerializedName("3")
    OVER_18(Integer.valueOf(3));
    
    private final Integer value;
    
    private GroupFullAgeLimits(final Integer value) {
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
