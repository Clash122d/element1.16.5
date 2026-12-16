// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ItemDigestTemplate implements EnumParam<String>
{
    @SerializedName("list")
    LIST("list"), 
    @SerializedName("grid")
    GRID("grid"), 
    @SerializedName("single")
    SINGLE("single");
    
    private final String value;
    
    private ItemDigestTemplate(final String value) {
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
