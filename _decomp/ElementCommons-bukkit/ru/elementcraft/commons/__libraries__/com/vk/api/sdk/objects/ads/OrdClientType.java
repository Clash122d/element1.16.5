// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum OrdClientType implements EnumParam<String>
{
    @SerializedName("person")
    PERSON("person"), 
    @SerializedName("individual")
    INDIVIDUAL("individual"), 
    @SerializedName("legal")
    LEGAL("legal"), 
    @SerializedName("foreign")
    FOREIGN("foreign"), 
    @SerializedName("unknown")
    UNKNOWN("unknown");
    
    private final String value;
    
    private OrdClientType(final String value) {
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
