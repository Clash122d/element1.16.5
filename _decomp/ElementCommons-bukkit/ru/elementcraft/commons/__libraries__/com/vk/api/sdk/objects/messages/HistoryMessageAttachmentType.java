// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum HistoryMessageAttachmentType implements EnumParam<String>
{
    @SerializedName("app_action")
    APP_ACTION("app_action"), 
    @SerializedName("audio")
    AUDIO("audio"), 
    @SerializedName("doc")
    DOC("doc"), 
    @SerializedName("link")
    LINK("link"), 
    @SerializedName("market")
    MARKET("market"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("wall")
    WALL("wall"), 
    @SerializedName("graffiti")
    GRAFFITI("graffiti"), 
    @SerializedName("audio_message")
    AUDIO_MESSAGE("audio_message");
    
    private final String value;
    
    private HistoryMessageAttachmentType(final String value) {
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
