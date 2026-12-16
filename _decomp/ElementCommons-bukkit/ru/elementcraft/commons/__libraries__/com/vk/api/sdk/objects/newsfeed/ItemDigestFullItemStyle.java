// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ItemDigestFullItemStyle implements EnumParam<String>
{
    @SerializedName("default")
    DEFAULT("default"), 
    @SerializedName("inversed")
    INVERSED("inversed"), 
    @SerializedName("spotlight")
    SPOTLIGHT("spotlight");
    
    private final String value;
    
    private ItemDigestFullItemStyle(final String value) {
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
