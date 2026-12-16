// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum EditOrderPaymentStatus implements EnumParam<String>
{
    @SerializedName("not_paid")
    NOT_PAID("not_paid"), 
    @SerializedName("paid")
    PAID("paid"), 
    @SerializedName("returned")
    RETURNED("returned");
    
    private final String value;
    
    private EditOrderPaymentStatus(final String value) {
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
