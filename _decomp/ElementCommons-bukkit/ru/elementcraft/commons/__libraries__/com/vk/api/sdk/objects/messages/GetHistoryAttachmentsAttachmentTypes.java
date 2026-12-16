// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetHistoryAttachmentsAttachmentTypes implements EnumParam<String>
{
    @SerializedName("app_action_games")
    APP_ACTION_GAMES("app_action_games"), 
    @SerializedName("app_action_mini_apps")
    APP_ACTION_MINI_APPS("app_action_mini_apps"), 
    @SerializedName("audio")
    AUDIO("audio"), 
    @SerializedName("audio_message")
    AUDIO_MESSAGE("audio_message"), 
    @SerializedName("clip")
    CLIP("clip"), 
    @SerializedName("doc")
    DOC("doc"), 
    @SerializedName("graffiti")
    GRAFFITI("graffiti"), 
    @SerializedName("link")
    LINK("link"), 
    @SerializedName("market")
    MARKET("market"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("share")
    SHARE("share"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("wall")
    WALL("wall");
    
    private final String value;
    
    private GetHistoryAttachmentsAttachmentTypes(final String value) {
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
