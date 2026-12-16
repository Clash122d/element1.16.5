// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum MessageAttachmentType implements EnumParam<String>
{
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("audio")
    AUDIO("audio"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("video_playlist")
    VIDEO_PLAYLIST("video_playlist"), 
    @SerializedName("doc")
    DOC("doc"), 
    @SerializedName("link")
    LINK("link"), 
    @SerializedName("market")
    MARKET("market"), 
    @SerializedName("gift")
    GIFT("gift"), 
    @SerializedName("sticker")
    STICKER("sticker"), 
    @SerializedName("wall")
    WALL("wall"), 
    @SerializedName("wall_reply")
    WALL_REPLY("wall_reply"), 
    @SerializedName("article")
    ARTICLE("article"), 
    @SerializedName("poll")
    POLL("poll"), 
    @SerializedName("call")
    CALL("call"), 
    @SerializedName("graffiti")
    GRAFFITI("graffiti"), 
    @SerializedName("audio_message")
    AUDIO_MESSAGE("audio_message");
    
    private final String value;
    
    private MessageAttachmentType(final String value) {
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
