// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ItemWallpostFeedbackType implements EnumParam<String>
{
    @SerializedName("buttons")
    BUTTONS("buttons"), 
    @SerializedName("stars")
    STARS("stars");
    
    private final String value;
    
    private ItemWallpostFeedbackType(final String value) {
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
