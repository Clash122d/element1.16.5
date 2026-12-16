// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SetTagsItemType implements EnumParam<String>
{
    @SerializedName("article")
    ARTICLE("article"), 
    @SerializedName("clip")
    CLIP("clip"), 
    @SerializedName("game")
    GAME("game"), 
    @SerializedName("link")
    LINK("link"), 
    @SerializedName("mini_app")
    MINI_APP("mini_app"), 
    @SerializedName("narrative")
    NARRATIVE("narrative"), 
    @SerializedName("page")
    PAGE("page"), 
    @SerializedName("podcast")
    PODCAST("podcast"), 
    @SerializedName("post")
    POST("post"), 
    @SerializedName("product")
    PRODUCT("product"), 
    @SerializedName("video")
    VIDEO("video"), 
    @SerializedName("youla_product")
    YOULA_PRODUCT("youla_product");
    
    private final String value;
    
    private SetTagsItemType(final String value) {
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
