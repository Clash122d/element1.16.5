// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PostType implements EnumParam<String>
{
    @SerializedName("post")
    POST("post"), 
    @SerializedName("copy")
    COPY("copy"), 
    @SerializedName("reply")
    REPLY("reply"), 
    @SerializedName("postpone")
    POSTPONE("postpone"), 
    @SerializedName("suggest")
    SUGGEST("suggest"), 
    @SerializedName("post_ads")
    POST_ADS("post_ads"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("clip")
    CLIP("clip");
    
    private final String value;
    
    private PostType(final String value) {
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
