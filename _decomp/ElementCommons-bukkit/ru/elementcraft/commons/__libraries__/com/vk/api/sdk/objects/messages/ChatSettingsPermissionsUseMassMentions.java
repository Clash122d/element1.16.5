// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ChatSettingsPermissionsUseMassMentions implements EnumParam<String>
{
    @SerializedName("owner")
    OWNER("owner"), 
    @SerializedName("owner_and_admins")
    OWNER_AND_ADMINS("owner_and_admins"), 
    @SerializedName("all")
    ALL("all");
    
    private final String value;
    
    private ChatSettingsPermissionsUseMassMentions(final String value) {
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
