// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum TagsSuggestionItemButtonStyle implements EnumParam<String>
{
    @SerializedName("primary")
    PRIMARY("primary"), 
    @SerializedName("secondary")
    SECONDARY("secondary");
    
    private final String value;
    
    private TagsSuggestionItemButtonStyle(final String value) {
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
