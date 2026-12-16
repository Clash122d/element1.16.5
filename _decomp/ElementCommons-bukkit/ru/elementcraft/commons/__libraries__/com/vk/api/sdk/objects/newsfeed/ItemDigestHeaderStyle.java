// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ItemDigestHeaderStyle implements EnumParam<String>
{
    @SerializedName("singleline")
    SINGLELINE("singleline"), 
    @SerializedName("multiline")
    MULTILINE("multiline");
    
    private final String value;
    
    private ItemDigestHeaderStyle(final String value) {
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
