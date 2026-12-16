// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum DomainResolvedType implements EnumParam<String>
{
    @SerializedName("user")
    USER("user"), 
    @SerializedName("group")
    GROUP("group"), 
    @SerializedName("application")
    APPLICATION("application"), 
    @SerializedName("page")
    PAGE("page"), 
    @SerializedName("vk_app")
    VK_APP("vk_app"), 
    @SerializedName("community_application")
    COMMUNITY_APPLICATION("community_application");
    
    private final String value;
    
    private DomainResolvedType(final String value) {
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
