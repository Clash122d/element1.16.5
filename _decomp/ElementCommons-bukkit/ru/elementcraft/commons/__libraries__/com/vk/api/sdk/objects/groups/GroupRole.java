// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupRole implements EnumParam<String>
{
    @SerializedName("moderator")
    MODERATOR("moderator"), 
    @SerializedName("editor")
    EDITOR("editor"), 
    @SerializedName("administrator")
    ADMINISTRATOR("administrator"), 
    @SerializedName("advertiser")
    ADVERTISER("advertiser");
    
    private final String value;
    
    private GroupRole(final String value) {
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
