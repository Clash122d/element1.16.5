// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetCatalogFilter implements EnumParam<String>
{
    @SerializedName("favorite")
    FAVORITE("favorite"), 
    @SerializedName("featured")
    FEATURED("featured"), 
    @SerializedName("installed")
    INSTALLED("installed"), 
    @SerializedName("new")
    NEW("new");
    
    private final String value;
    
    private GetCatalogFilter(final String value) {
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
