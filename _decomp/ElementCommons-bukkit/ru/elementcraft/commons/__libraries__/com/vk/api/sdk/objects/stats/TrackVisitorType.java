// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum TrackVisitorType implements EnumParam<String>
{
    @SerializedName("activity")
    ACTIVITY("activity"), 
    @SerializedName("close")
    CLOSE("close"), 
    @SerializedName("open")
    OPEN("open");
    
    private final String value;
    
    private TrackVisitorType(final String value) {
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
