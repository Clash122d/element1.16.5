// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ClickableStickerStyle implements EnumParam<String>
{
    @SerializedName("transparent")
    TRANSPARENT("transparent"), 
    @SerializedName("blue_gradient")
    BLUE_GRADIENT("blue_gradient"), 
    @SerializedName("red_gradient")
    RED_GRADIENT("red_gradient"), 
    @SerializedName("underline")
    UNDERLINE("underline"), 
    @SerializedName("blue")
    BLUE("blue"), 
    @SerializedName("green")
    GREEN("green"), 
    @SerializedName("white")
    WHITE("white"), 
    @SerializedName("question_reply")
    QUESTION_REPLY("question_reply"), 
    @SerializedName("light")
    LIGHT("light"), 
    @SerializedName("impressive")
    IMPRESSIVE("impressive"), 
    @SerializedName("dark")
    DARK("dark"), 
    @SerializedName("accent_background")
    ACCENT_BACKGROUND("accent_background"), 
    @SerializedName("accent_text")
    ACCENT_TEXT("accent_text"), 
    @SerializedName("dark_unique")
    DARK_UNIQUE("dark_unique"), 
    @SerializedName("light_unique")
    LIGHT_UNIQUE("light_unique"), 
    @SerializedName("light_text")
    LIGHT_TEXT("light_text"), 
    @SerializedName("dark_text")
    DARK_TEXT("dark_text"), 
    @SerializedName("black")
    BLACK("black"), 
    @SerializedName("dark_without_bg")
    DARK_WITHOUT_BG("dark_without_bg"), 
    @SerializedName("light_without_bg")
    LIGHT_WITHOUT_BG("light_without_bg"), 
    @SerializedName("rectangle")
    RECTANGLE("rectangle"), 
    @SerializedName("circle")
    CIRCLE("circle"), 
    @SerializedName("poop")
    POOP("poop"), 
    @SerializedName("heart")
    HEART("heart"), 
    @SerializedName("star")
    STAR("star");
    
    private final String value;
    
    private ClickableStickerStyle(final String value) {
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
