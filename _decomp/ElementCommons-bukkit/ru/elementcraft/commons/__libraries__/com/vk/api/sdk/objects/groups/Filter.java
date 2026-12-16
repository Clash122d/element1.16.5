// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum Filter implements EnumParam<String>
{
    @SerializedName("admin")
    ADMIN("admin"), 
    @SerializedName("editor")
    EDITOR("editor"), 
    @SerializedName("moder")
    MODER("moder"), 
    @SerializedName("advertiser")
    ADVERTISER("advertiser"), 
    @SerializedName("groups")
    GROUPS("groups"), 
    @SerializedName("publics")
    PUBLICS("publics"), 
    @SerializedName("events")
    EVENTS("events"), 
    @SerializedName("has_addresses")
    HAS_ADDRESSES("has_addresses");
    
    private final String value;
    
    private Filter(final String value) {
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
