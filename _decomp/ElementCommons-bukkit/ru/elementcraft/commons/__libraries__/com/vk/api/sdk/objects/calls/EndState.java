// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.calls;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum EndState implements EnumParam<String>
{
    @SerializedName("canceled_by_initiator")
    CANCELED_BY_INITIATOR("canceled_by_initiator"), 
    @SerializedName("canceled_by_receiver")
    CANCELED_BY_RECEIVER("canceled_by_receiver"), 
    @SerializedName("reached")
    REACHED("reached");
    
    private final String value;
    
    private EndState(final String value) {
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
