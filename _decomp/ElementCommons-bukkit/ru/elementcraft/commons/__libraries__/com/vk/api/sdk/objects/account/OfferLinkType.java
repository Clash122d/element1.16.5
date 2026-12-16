// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum OfferLinkType implements EnumParam<String>
{
    @SerializedName("profile")
    PROFILE("profile"), 
    @SerializedName("group")
    GROUP("group"), 
    @SerializedName("app")
    APP("app");
    
    private final String value;
    
    private OfferLinkType(final String value) {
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
