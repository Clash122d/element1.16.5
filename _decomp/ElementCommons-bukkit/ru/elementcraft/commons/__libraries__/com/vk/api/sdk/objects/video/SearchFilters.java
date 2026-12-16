// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SearchFilters implements EnumParam<String>
{
    @SerializedName("long")
    LONG("long"), 
    @SerializedName("short")
    SHORT("short"), 
    @SerializedName("vimeo")
    VIMEO("vimeo"), 
    @SerializedName("vk")
    VK("vk"), 
    @SerializedName("youtube")
    YOUTUBE("youtube");
    
    private final String value;
    
    private SearchFilters(final String value) {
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
