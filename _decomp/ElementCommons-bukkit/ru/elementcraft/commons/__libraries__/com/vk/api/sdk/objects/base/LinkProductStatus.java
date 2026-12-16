// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum LinkProductStatus implements EnumParam<String>
{
    @SerializedName("active")
    ACTIVE("active"), 
    @SerializedName("blocked")
    BLOCKED("blocked"), 
    @SerializedName("sold")
    SOLD("sold"), 
    @SerializedName("deleted")
    DELETED("deleted"), 
    @SerializedName("archived")
    ARCHIVED("archived");
    
    private final String value;
    
    private LinkProductStatus(final String value) {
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
