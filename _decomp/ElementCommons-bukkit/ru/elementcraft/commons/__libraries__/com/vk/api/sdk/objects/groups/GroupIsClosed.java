// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupIsClosed implements EnumParam<Integer>
{
    @SerializedName("0")
    OPEN(Integer.valueOf(0)), 
    @SerializedName("1")
    CLOSED(Integer.valueOf(1)), 
    @SerializedName("2")
    PRIVATE(Integer.valueOf(2));
    
    private final Integer value;
    
    private GroupIsClosed(final Integer value) {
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
