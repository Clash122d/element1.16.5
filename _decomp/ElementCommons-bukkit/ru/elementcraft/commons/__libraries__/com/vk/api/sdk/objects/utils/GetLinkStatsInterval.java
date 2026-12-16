// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetLinkStatsInterval implements EnumParam<String>
{
    @SerializedName("day")
    DAY("day"), 
    @SerializedName("forever")
    FOREVER("forever"), 
    @SerializedName("hour")
    HOUR("hour"), 
    @SerializedName("month")
    MONTH("month"), 
    @SerializedName("week")
    WEEK("week");
    
    private final String value;
    
    private GetLinkStatsInterval(final String value) {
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
