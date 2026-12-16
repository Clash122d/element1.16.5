// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum PrivacySettings implements EnumParam<Integer>
{
    @SerializedName("0")
    COMMUNITY_MANAGERS_ONLY(Integer.valueOf(0)), 
    @SerializedName("1")
    COMMUNITY_MEMBERS_ONLY(Integer.valueOf(1)), 
    @SerializedName("2")
    EVERYONE(Integer.valueOf(2));
    
    private final Integer value;
    
    private PrivacySettings(final Integer value) {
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
