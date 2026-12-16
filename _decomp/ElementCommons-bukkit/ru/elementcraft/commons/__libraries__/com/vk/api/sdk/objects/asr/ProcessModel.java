// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.asr;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ProcessModel implements EnumParam<String>
{
    @SerializedName("neutral")
    NEUTRAL("neutral"), 
    @SerializedName("spontaneous")
    SPONTANEOUS("spontaneous");
    
    private final String value;
    
    private ProcessModel(final String value) {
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
