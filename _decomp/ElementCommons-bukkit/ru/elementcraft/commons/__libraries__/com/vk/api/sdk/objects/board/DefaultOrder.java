// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum DefaultOrder implements EnumParam<Integer>
{
    @SerializedName("1")
    DESC_UPDATED(Integer.valueOf(1)), 
    @SerializedName("2")
    DESC_CREATED(Integer.valueOf(2)), 
    @SerializedName("-1")
    ASC_UPDATED(Integer.valueOf(-1)), 
    @SerializedName("-2")
    ASC_CREATED(Integer.valueOf(-2));
    
    private final Integer value;
    
    private DefaultOrder(final Integer value) {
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
