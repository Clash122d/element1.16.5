// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum UnsubscribeType implements EnumParam<String>
{
    @SerializedName("clip")
    CLIP("clip"), 
    @SerializedName("market")
    MARKET("market"), 
    @SerializedName("note")
    NOTE("note"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("post")
    POST("post"), 
    @SerializedName("topic")
    TOPIC("topic"), 
    @SerializedName("video")
    VIDEO("video");
    
    private final String value;
    
    private UnsubscribeType(final String value) {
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
