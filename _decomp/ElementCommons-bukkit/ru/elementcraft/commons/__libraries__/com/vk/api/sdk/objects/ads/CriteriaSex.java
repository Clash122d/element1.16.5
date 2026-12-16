// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CriteriaSex implements EnumParam<String>
{
    @SerializedName("0")
    ANY("0"), 
    @SerializedName("1")
    MALE("1"), 
    @SerializedName("2")
    FEMALE("2");
    
    private final String value;
    
    private CriteriaSex(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toLowerCase();
    }
}
