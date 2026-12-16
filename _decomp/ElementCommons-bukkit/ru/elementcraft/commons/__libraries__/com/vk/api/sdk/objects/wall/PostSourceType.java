// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PostSourceType implements EnumParam<String>
{
    @SerializedName("vk")
    VK("vk"), 
    @SerializedName("widget")
    WIDGET("widget"), 
    @SerializedName("api")
    API("api"), 
    @SerializedName("rss")
    RSS("rss"), 
    @SerializedName("sms")
    SMS("sms"), 
    @SerializedName("mvk")
    MVK("mvk");
    
    private final String value;
    
    private PostSourceType(final String value) {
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
