// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CommentMediaType implements EnumParam<String>
{
    @SerializedName("audio")
    AUDIO("audio"), 
    @SerializedName("photo")
    PHOTO("photo"), 
    @SerializedName("video")
    VIDEO("video");
    
    private final String value;
    
    private CommentMediaType(final String value) {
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
