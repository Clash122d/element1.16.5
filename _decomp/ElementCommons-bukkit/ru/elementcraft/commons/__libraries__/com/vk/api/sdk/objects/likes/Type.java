// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum Type implements EnumParam<String>
{
    @SerializedName("post")
    POST("post"), 
    @SerializedName("comment")
    COMMENT("comment"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("audio")
    AUDIO("audio"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("note")
    NOTE("note"), 
    @SerializedName("market")
    MARKET("market"), 
    @SerializedName("photo_comment")
    PHOTO_COMMENT("photo_comment"), 
    @SerializedName("video_comment")
    VIDEO_COMMENT("video_comment"), 
    @SerializedName("topic_comment")
    TOPIC_COMMENT("topic_comment"), 
    @SerializedName("market_comment")
    MARKET_COMMENT("market_comment"), 
    @SerializedName("sitepage")
    SITEPAGE("sitepage"), 
    @SerializedName("textpost")
    TEXTPOST("textpost"), 
    @SerializedName("community_review")
    COMMUNITY_REVIEW("community_review"), 
    @SerializedName("story")
    STORY("story"), 
    @SerializedName("group_like")
    GROUP_LIKE("group_like");
    
    private final String value;
    
    private Type(final String value) {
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
