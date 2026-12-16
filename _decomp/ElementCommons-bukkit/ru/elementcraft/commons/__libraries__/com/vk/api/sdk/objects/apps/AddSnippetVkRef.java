// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum AddSnippetVkRef implements EnumParam<String>
{
    @SerializedName("snippet_im")
    SNIPPET_IM("snippet_im"), 
    @SerializedName("snippet_post")
    SNIPPET_POST("snippet_post");
    
    private final String value;
    
    private AddSnippetVkRef(final String value) {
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
