// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public enum StreamingEventType
{
    @SerializedName("post")
    POST("post"), 
    @SerializedName("comment")
    COMMENT("comment"), 
    @SerializedName("share")
    SHARE("share");
    
    private final String value;
    
    private StreamingEventType(final String value) {
        this.value = value;
    }
    
    public String getValue() {
        return this.value;
    }
}
