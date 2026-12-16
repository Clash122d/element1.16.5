// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CheckLinkLinkType implements EnumParam<String>
{
    @SerializedName("application")
    APPLICATION("application"), 
    @SerializedName("community")
    COMMUNITY("community"), 
    @SerializedName("mobile_app")
    MOBILE_APP("mobile_app"), 
    @SerializedName("post")
    POST("post"), 
    @SerializedName("site")
    SITE("site"), 
    @SerializedName("user")
    USER("user"), 
    @SerializedName("user_post")
    USER_POST("user_post"), 
    @SerializedName("video")
    VIDEO("video");
    
    private final String value;
    
    private CheckLinkLinkType(final String value) {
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
