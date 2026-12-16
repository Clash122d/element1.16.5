// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupFullVideoNotificationsStatus implements EnumParam<String>
{
    @SerializedName("none")
    NONE("none"), 
    @SerializedName("all")
    ALL("all"), 
    @SerializedName("preferred")
    PREFERRED("preferred");
    
    private final String value;
    
    private GroupFullVideoNotificationsStatus(final String value) {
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
