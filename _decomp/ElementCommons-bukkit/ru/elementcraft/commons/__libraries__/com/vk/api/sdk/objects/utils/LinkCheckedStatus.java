// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum LinkCheckedStatus implements EnumParam<String>
{
    @SerializedName("not_banned")
    NOT_BANNED("not_banned"), 
    @SerializedName("banned")
    BANNED("banned"), 
    @SerializedName("processing")
    PROCESSING("processing");
    
    private final String value;
    
    private LinkCheckedStatus(final String value) {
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
