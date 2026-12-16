// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PushParamsSettings implements EnumParam<String>
{
    @SerializedName("on")
    ON("on"), 
    @SerializedName("off")
    OFF("off"), 
    @SerializedName("fr_of_fr")
    FR_OF_FR("fr_of_fr");
    
    private final String value;
    
    private PushParamsSettings(final String value) {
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
