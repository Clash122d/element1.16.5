// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum UserTypeForXtrInvitedBy implements EnumParam<String>
{
    @SerializedName("profile")
    PROFILE("profile"), 
    @SerializedName("group")
    GROUP("group");
    
    private final String value;
    
    private UserTypeForXtrInvitedBy(final String value) {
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
