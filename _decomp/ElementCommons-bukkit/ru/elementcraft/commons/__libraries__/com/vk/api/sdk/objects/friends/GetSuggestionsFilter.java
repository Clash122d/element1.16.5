// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetSuggestionsFilter implements EnumParam<String>
{
    @SerializedName("mutual")
    MUTUAL("mutual"), 
    @SerializedName("contacts")
    CONTACTS("contacts"), 
    @SerializedName("mutual_contacts")
    MUTUAL_CONTACTS("mutual_contacts");
    
    private final String value;
    
    private GetSuggestionsFilter(final String value) {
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
