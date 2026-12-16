// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetMembersFilter implements EnumParam<String>
{
    @SerializedName("donut")
    DONUT("donut"), 
    @SerializedName("friends")
    FRIENDS("friends"), 
    @SerializedName("managers")
    MANAGERS("managers"), 
    @SerializedName("unsure")
    UNSURE("unsure");
    
    private final String value;
    
    private GetMembersFilter(final String value) {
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
