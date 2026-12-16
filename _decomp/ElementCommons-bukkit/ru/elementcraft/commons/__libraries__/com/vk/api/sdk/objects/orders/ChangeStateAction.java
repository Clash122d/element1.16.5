// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ChangeStateAction implements EnumParam<String>
{
    @SerializedName("cancel")
    CANCEL("cancel"), 
    @SerializedName("charge")
    CHARGE("charge"), 
    @SerializedName("refund")
    REFUND("refund");
    
    private final String value;
    
    private ChangeStateAction(final String value) {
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
