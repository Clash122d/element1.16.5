// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetLinkStatsSource implements EnumParam<String>
{
    @SerializedName("vk_cc")
    VK_CC("vk_cc"), 
    @SerializedName("vk_link")
    VK_LINK("vk_link");
    
    private final String value;
    
    private GetLinkStatsSource(final String value) {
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
