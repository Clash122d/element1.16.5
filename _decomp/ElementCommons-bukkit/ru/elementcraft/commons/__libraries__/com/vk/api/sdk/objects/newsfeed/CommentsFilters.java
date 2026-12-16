// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CommentsFilters implements EnumParam<String>
{
    @SerializedName("post")
    POST("post"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("topic")
    TOPIC("topic"), 
    @SerializedName("note")
    NOTE("note");
    
    private final String value;
    
    private CommentsFilters(final String value) {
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
