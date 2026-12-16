// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupAgeLimits implements EnumParam<Integer>
{
    @SerializedName("1")
    UNLIMITED(Integer.valueOf(1)), 
    @SerializedName("2")
    _16_PLUS(Integer.valueOf(2)), 
    @SerializedName("3")
    _18_PLUS(Integer.valueOf(3));
    
    private final Integer value;
    
    private GroupAgeLimits(final Integer value) {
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
