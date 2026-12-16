// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SaveProfileInfoSex implements EnumParam<Integer>
{
    @SerializedName("0")
    UNDEFINED(Integer.valueOf(0)), 
    @SerializedName("1")
    FEMALE(Integer.valueOf(1)), 
    @SerializedName("2")
    MALE(Integer.valueOf(2));
    
    private final Integer value;
    
    private SaveProfileInfoSex(final Integer value) {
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
