// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum OwnerType implements EnumParam<String>
{
    @SerializedName("base")
    BASE("base"), 
    @SerializedName("pro")
    PRO("pro"), 
    @SerializedName("disabled")
    DISABLED("disabled");
    
    private final String value;
    
    private OwnerType(final String value) {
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
