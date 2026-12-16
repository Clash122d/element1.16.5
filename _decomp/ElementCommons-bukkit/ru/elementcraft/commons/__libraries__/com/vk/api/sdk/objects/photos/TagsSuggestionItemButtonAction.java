// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum TagsSuggestionItemButtonAction implements EnumParam<String>
{
    @SerializedName("confirm")
    CONFIRM("confirm"), 
    @SerializedName("decline")
    DECLINE("decline"), 
    @SerializedName("show_tags")
    SHOW_TAGS("show_tags");
    
    private final String value;
    
    private TagsSuggestionItemButtonAction(final String value) {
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
