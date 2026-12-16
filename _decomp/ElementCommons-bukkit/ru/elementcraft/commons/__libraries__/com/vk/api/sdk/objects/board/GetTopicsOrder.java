// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetTopicsOrder implements EnumParam<Integer>
{
    @SerializedName("1")
    UPDATED_DESC(Integer.valueOf(1)), 
    @SerializedName("2")
    CREATED_DESC(Integer.valueOf(2)), 
    @SerializedName("-1")
    UPDATED_ASC(Integer.valueOf(-1)), 
    @SerializedName("-2")
    CREATED_ASC(Integer.valueOf(-2)), 
    @SerializedName("0")
    AS_BY_ADMINISTRATOR(Integer.valueOf(0));
    
    private final Integer value;
    
    private GetTopicsOrder(final Integer value) {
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
