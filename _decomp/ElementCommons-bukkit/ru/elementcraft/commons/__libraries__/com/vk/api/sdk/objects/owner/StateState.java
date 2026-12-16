// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.owner;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum StateState implements EnumParam<Integer>
{
    @SerializedName("1")
    BANNED(Integer.valueOf(1)), 
    @SerializedName("2")
    ADULT(Integer.valueOf(2)), 
    @SerializedName("3")
    HIDDEN(Integer.valueOf(3)), 
    @SerializedName("4")
    DELETED(Integer.valueOf(4)), 
    @SerializedName("5")
    BLACKLISTED(Integer.valueOf(5));
    
    private final Integer value;
    
    private StateState(final Integer value) {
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
