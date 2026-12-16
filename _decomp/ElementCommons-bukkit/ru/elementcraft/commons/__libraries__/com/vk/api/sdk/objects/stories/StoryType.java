// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum StoryType implements EnumParam<String>
{
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("live_active")
    LIVE_ACTIVE("live_active"), 
    @SerializedName("live_finished")
    LIVE_FINISHED("live_finished");
    
    private final String value;
    
    private StoryType(final String value) {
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
