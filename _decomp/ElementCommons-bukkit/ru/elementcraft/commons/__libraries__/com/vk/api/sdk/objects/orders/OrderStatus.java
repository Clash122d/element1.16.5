// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum OrderStatus implements EnumParam<String>
{
    @SerializedName("created")
    CREATED("created"), 
    @SerializedName("charged")
    CHARGED("charged"), 
    @SerializedName("refunded")
    REFUNDED("refunded"), 
    @SerializedName("chargeable")
    CHARGEABLE("chargeable"), 
    @SerializedName("cancelled")
    CANCELLED("cancelled"), 
    @SerializedName("declined")
    DECLINED("declined");
    
    private final String value;
    
    private OrderStatus(final String value) {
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
