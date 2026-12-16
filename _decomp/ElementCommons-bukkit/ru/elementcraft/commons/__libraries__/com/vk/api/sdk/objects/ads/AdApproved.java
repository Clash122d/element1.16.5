// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum AdApproved implements EnumParam<Integer>
{
    @SerializedName("0")
    NOT_MODERATED(Integer.valueOf(0)), 
    @SerializedName("1")
    PENDING_MODERATION(Integer.valueOf(1)), 
    @SerializedName("2")
    APPROVED(Integer.valueOf(2)), 
    @SerializedName("3")
    REJECTED(Integer.valueOf(3));
    
    private final Integer value;
    
    private AdApproved(final Integer value) {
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
