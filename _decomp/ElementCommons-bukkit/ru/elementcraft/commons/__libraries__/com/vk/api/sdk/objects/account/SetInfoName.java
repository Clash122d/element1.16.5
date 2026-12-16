// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SetInfoName implements EnumParam<String>
{
    @SerializedName("audio_autoplay")
    AUDIO_AUTOPLAY("audio_autoplay"), 
    @SerializedName("intro")
    INTRO("intro"), 
    @SerializedName("no_wall_replies")
    NO_WALL_REPLIES("no_wall_replies"), 
    @SerializedName("own_posts_default")
    OWN_POSTS_DEFAULT("own_posts_default");
    
    private final String value;
    
    private SetInfoName(final String value) {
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
