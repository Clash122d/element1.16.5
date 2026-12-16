// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ClickableStickerType implements EnumParam<String>
{
    @SerializedName("hashtag")
    HASHTAG("hashtag"), 
    @SerializedName("mention")
    MENTION("mention"), 
    @SerializedName("link")
    LINK("link"), 
    @SerializedName("question")
    QUESTION("question"), 
    @SerializedName("place")
    PLACE("place"), 
    @SerializedName("market_item")
    MARKET_ITEM("market_item"), 
    @SerializedName("music")
    MUSIC("music"), 
    @SerializedName("story_reply")
    STORY_REPLY("story_reply"), 
    @SerializedName("owner")
    OWNER("owner"), 
    @SerializedName("post")
    POST("post"), 
    @SerializedName("poll")
    POLL("poll"), 
    @SerializedName("sticker")
    STICKER("sticker"), 
    @SerializedName("app")
    APP("app"), 
    @SerializedName("situational_theme")
    SITUATIONAL_THEME("situational_theme"), 
    @SerializedName("playlist")
    PLAYLIST("playlist"), 
    @SerializedName("clip")
    CLIP("clip"), 
    @SerializedName("situational_template")
    SITUATIONAL_TEMPLATE("situational_template");
    
    private final String value;
    
    private ClickableStickerType(final String value) {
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
