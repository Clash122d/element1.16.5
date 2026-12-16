// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum Lang implements EnumParam<String>
{
    @SerializedName("ru")
    RUSSIAN("ru"), 
    @SerializedName("ua")
    UKRAINIAN("ua"), 
    @SerializedName("be")
    BELARUSIAN("be"), 
    @SerializedName("en")
    ENGLISH("en"), 
    @SerializedName("es")
    SPANISH("es"), 
    @SerializedName("fi")
    FINNISH("fi"), 
    @SerializedName("de")
    GERMAN("de"), 
    @SerializedName("it")
    ITALIAN("it");
    
    private final String value;
    
    private Lang(final String value) {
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
