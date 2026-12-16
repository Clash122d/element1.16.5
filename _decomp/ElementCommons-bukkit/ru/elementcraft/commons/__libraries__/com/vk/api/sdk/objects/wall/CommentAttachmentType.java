// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CommentAttachmentType implements EnumParam<String>
{
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("audio")
    AUDIO("audio"), 
    @SerializedName("audio_playlist")
    AUDIO_PLAYLIST("audio_playlist"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("doc")
    DOC("doc"), 
    @SerializedName("link")
    LINK("link"), 
    @SerializedName("note")
    NOTE("note"), 
    @SerializedName("page")
    PAGE("page"), 
    @SerializedName("market_market_album")
    MARKET_MARKET_ALBUM("market_market_album"), 
    @SerializedName("market")
    MARKET("market"), 
    @SerializedName("sticker")
    STICKER("sticker"), 
    @SerializedName("graffiti")
    GRAFFITI("graffiti");
    
    private final String value;
    
    private CommentAttachmentType(final String value) {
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
