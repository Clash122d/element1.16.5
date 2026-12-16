// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum VideoType implements EnumParam<String>
{
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("music_video")
    MUSIC_VIDEO("music_video"), 
    @SerializedName("movie")
    MOVIE("movie"), 
    @SerializedName("live")
    LIVE("live"), 
    @SerializedName("short_video")
    SHORT_VIDEO("short_video");
    
    private final String value;
    
    private VideoType(final String value) {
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
