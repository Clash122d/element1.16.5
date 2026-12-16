// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SetActivityType implements EnumParam<String>
{
    @SerializedName("audiomessage")
    AUDIOMESSAGE("audiomessage"), 
    @SerializedName("file")
    FILE("file"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("typing")
    TYPING("typing"), 
    @SerializedName("video")
    VIDEO("video");
    
    private final String value;
    
    private SetActivityType(final String value) {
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
