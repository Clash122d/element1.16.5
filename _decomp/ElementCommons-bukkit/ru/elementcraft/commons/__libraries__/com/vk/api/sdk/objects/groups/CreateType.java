// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CreateType implements EnumParam<String>
{
    @SerializedName("event")
    EVENT("event"), 
    @SerializedName("group")
    GROUP("group"), 
    @SerializedName("public")
    PUBLIC("public");
    
    private final String value;
    
    private CreateType(final String value) {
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
