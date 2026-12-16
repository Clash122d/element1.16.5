// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum IgnoreItemType implements EnumParam<String>
{
    @SerializedName("wall")
    POST_ON_THE_WALL("wall"), 
    @SerializedName("tag")
    TAG_ON_A_PHOTO("tag"), 
    @SerializedName("profilephoto")
    PROFILE_PHOTO("profilephoto"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("audio")
    AUDIO("audio");
    
    private final String value;
    
    private IgnoreItemType(final String value) {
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
