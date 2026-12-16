// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetHistoryRev implements EnumParam<Integer>
{
    @SerializedName("1")
    CHRONOLOGICAL(Integer.valueOf(1)), 
    @SerializedName("0")
    REVERSE_CHRONOLOGICAL(Integer.valueOf(0));
    
    private final Integer value;
    
    private GetHistoryRev(final Integer value) {
        this.value = value;
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toString().toLowerCase();
    }
}
