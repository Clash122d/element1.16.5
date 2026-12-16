// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetPagesType implements EnumParam<String>
{
    @SerializedName("groups")
    GROUPS("groups"), 
    @SerializedName("hints")
    HINTS("hints"), 
    @SerializedName("users")
    USERS("users");
    
    private final String value;
    
    private GetPagesType(final String value) {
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
