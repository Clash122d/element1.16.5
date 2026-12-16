// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum NewsfeedItemType implements EnumParam<String>
{
    @SerializedName("post")
    POST("post"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("photo_tag")
    PHOTO_TAG("photo_tag"), 
    @SerializedName("wall_photo")
    WALL_PHOTO("wall_photo"), 
    @SerializedName("friend")
    FRIEND("friend"), 
    @SerializedName("audio")
    AUDIO("audio"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("topic")
    TOPIC("topic"), 
    @SerializedName("digest")
    DIGEST("digest"), 
    @SerializedName("stories")
    STORIES("stories"), 
    @SerializedName("note")
    NOTE("note"), 
    @SerializedName("audio_playlist")
    AUDIO_PLAYLIST("audio_playlist"), 
    @SerializedName("clip")
    CLIP("clip"), 
    @SerializedName("clips_retention")
    CLIPS_RETENTION("clips_retention");
    
    private final String value;
    
    private NewsfeedItemType(final String value) {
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
