// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetInterval implements EnumParam<String>
{
    @SerializedName("all")
    ALL("all"), 
    @SerializedName("day")
    DAY("day"), 
    @SerializedName("month")
    MONTH("month"), 
    @SerializedName("week")
    WEEK("week"), 
    @SerializedName("year")
    YEAR("year");
    
    private final String value;
    
    private GetInterval(final String value) {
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
