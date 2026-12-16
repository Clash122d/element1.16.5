// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum WallpostAttachmentType implements EnumParam<String>
{
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("photos_list")
    PHOTOS_LIST("photos_list"), 
    @SerializedName("posted_photo")
    POSTED_PHOTO("posted_photo"), 
    @SerializedName("audio")
    AUDIO("audio"), 
    @SerializedName("audio_playlist")
    AUDIO_PLAYLIST("audio_playlist"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("clip")
    CLIP("clip"), 
    @SerializedName("video_playlist")
    VIDEO_PLAYLIST("video_playlist"), 
    @SerializedName("doc")
    DOC("doc"), 
    @SerializedName("link")
    LINK("link"), 
    @SerializedName("graffiti")
    GRAFFITI("graffiti"), 
    @SerializedName("note")
    NOTE("note"), 
    @SerializedName("app")
    APP("app"), 
    @SerializedName("poll")
    POLL("poll"), 
    @SerializedName("page")
    PAGE("page"), 
    @SerializedName("album")
    ALBUM("album"), 
    @SerializedName("market_album")
    MARKET_ALBUM("market_album"), 
    @SerializedName("market")
    MARKET("market"), 
    @SerializedName("event")
    EVENT("event"), 
    @SerializedName("donut_link")
    DONUT_LINK("donut_link"), 
    @SerializedName("article")
    ARTICLE("article"), 
    @SerializedName("textlive")
    TEXTLIVE("textlive"), 
    @SerializedName("textpost")
    TEXTPOST("textpost"), 
    @SerializedName("textpost_publish")
    TEXTPOST_PUBLISH("textpost_publish"), 
    @SerializedName("situational_theme")
    SITUATIONAL_THEME("situational_theme"), 
    @SerializedName("group")
    GROUP("group"), 
    @SerializedName("sticker")
    STICKER("sticker"), 
    @SerializedName("podcast")
    PODCAST("podcast");
    
    private final String value;
    
    private WallpostAttachmentType(final String value) {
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
