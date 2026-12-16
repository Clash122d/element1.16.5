// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum AccessRole implements EnumParam<String>
{
    @SerializedName("admin")
    ADMIN("admin"), 
    @SerializedName("manager")
    MANAGER("manager"), 
    @SerializedName("reports")
    REPORTS("reports");
    
    private final String value;
    
    private AccessRole(final String value) {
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
