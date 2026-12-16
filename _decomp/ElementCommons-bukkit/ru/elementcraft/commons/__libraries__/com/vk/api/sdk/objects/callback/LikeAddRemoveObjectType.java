// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum LikeAddRemoveObjectType implements EnumParam<String>
{
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("post")
    POST("post"), 
    @SerializedName("comment")
    COMMENT("comment"), 
    @SerializedName("note")
    NOTE("note"), 
    @SerializedName("topic_comment")
    TOPIC_COMMENT("topic_comment"), 
    @SerializedName("photo_comment")
    PHOTO_COMMENT("photo_comment"), 
    @SerializedName("video_comment")
    VIDEO_COMMENT("video_comment"), 
    @SerializedName("market")
    MARKET("market"), 
    @SerializedName("market_comment")
    MARKET_COMMENT("market_comment");
    
    private final String value;
    
    private LikeAddRemoveObjectType(final String value) {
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
