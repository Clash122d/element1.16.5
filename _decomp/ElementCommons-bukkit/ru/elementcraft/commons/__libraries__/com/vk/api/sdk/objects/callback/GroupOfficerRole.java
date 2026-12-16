// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupOfficerRole implements EnumParam<Integer>
{
    @SerializedName("0")
    NONE(Integer.valueOf(0)), 
    @SerializedName("1")
    MODERATOR(Integer.valueOf(1)), 
    @SerializedName("2")
    EDITOR(Integer.valueOf(2)), 
    @SerializedName("3")
    ADMINISTRATOR(Integer.valueOf(3));
    
    private final Integer value;
    
    private GroupOfficerRole(final Integer value) {
        this.value = value;
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toString().toLowerCase();
    }
}
