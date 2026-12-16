// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum StatsEventType implements EnumParam<String>
{
    @SerializedName("post")
    POST("post"), 
    @SerializedName("comment")
    COMMENT("comment"), 
    @SerializedName("share")
    SHARE("share");
    
    private final String value;
    
    private StatsEventType(final String value) {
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
