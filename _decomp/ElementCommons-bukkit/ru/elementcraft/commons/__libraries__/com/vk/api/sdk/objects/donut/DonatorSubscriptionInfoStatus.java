// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.donut;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum DonatorSubscriptionInfoStatus implements EnumParam<String>
{
    @SerializedName("active")
    ACTIVE("active"), 
    @SerializedName("expiring")
    EXPIRING("expiring");
    
    private final String value;
    
    private DonatorSubscriptionInfoStatus(final String value) {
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
