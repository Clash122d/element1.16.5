// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum BookmarkType implements EnumParam<String>
{
    @SerializedName("post")
    POST("post"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("product")
    PRODUCT("product"), 
    @SerializedName("article")
    ARTICLE("article"), 
    @SerializedName("link")
    LINK("link"), 
    @SerializedName("clip")
    CLIP("clip");
    
    private final String value;
    
    private BookmarkType(final String value) {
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
