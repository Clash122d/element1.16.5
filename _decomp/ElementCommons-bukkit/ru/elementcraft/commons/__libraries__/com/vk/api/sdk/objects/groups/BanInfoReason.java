// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum BanInfoReason implements EnumParam<Integer>
{
    @SerializedName("0")
    OTHER(Integer.valueOf(0)), 
    @SerializedName("1")
    SPAM(Integer.valueOf(1)), 
    @SerializedName("2")
    VERBAL_ABUSE(Integer.valueOf(2)), 
    @SerializedName("3")
    STRONG_LANGUAGE(Integer.valueOf(3)), 
    @SerializedName("4")
    FLOOD(Integer.valueOf(4));
    
    private final Integer value;
    
    private BanInfoReason(final Integer value) {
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
