// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetPlatform implements EnumParam<String>
{
    @SerializedName("android")
    ANDROID("android"), 
    @SerializedName("ios")
    IOS("ios"), 
    @SerializedName("web")
    WEB("web");
    
    private final String value;
    
    private GetPlatform(final String value) {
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
