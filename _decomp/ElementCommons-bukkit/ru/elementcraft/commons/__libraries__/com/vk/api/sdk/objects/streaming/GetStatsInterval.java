// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetStatsInterval implements EnumParam<String>
{
    @SerializedName("1h")
    _1H("1h"), 
    @SerializedName("24h")
    _24H("24h"), 
    @SerializedName("5m")
    _5M("5m");
    
    private final String value;
    
    private GetStatsInterval(final String value) {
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
