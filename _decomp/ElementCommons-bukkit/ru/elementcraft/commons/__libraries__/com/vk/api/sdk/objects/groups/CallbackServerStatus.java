// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CallbackServerStatus implements EnumParam<String>
{
    @SerializedName("unconfigured")
    UNCONFIGURED("unconfigured"), 
    @SerializedName("failed")
    FAILED("failed"), 
    @SerializedName("wait")
    WAIT("wait"), 
    @SerializedName("ok")
    OK("ok");
    
    private final String value;
    
    private CallbackServerStatus(final String value) {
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
