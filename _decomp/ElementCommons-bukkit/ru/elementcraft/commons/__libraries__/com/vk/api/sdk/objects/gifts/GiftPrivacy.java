// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.gifts;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GiftPrivacy implements EnumParam<Integer>
{
    @SerializedName("0")
    NAME_AND_MESSAGE_FOR_ALL(Integer.valueOf(0)), 
    @SerializedName("1")
    NAME_FOR_ALL(Integer.valueOf(1)), 
    @SerializedName("2")
    NAME_AND_MESSAGE_FOR_RECIPIENT_ONLY(Integer.valueOf(2));
    
    private final Integer value;
    
    private GiftPrivacy(final Integer value) {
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
