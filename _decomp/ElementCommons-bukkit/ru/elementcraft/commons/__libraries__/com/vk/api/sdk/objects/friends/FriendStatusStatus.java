// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum FriendStatusStatus implements EnumParam<Integer>
{
    @SerializedName("0")
    NOT_A_FRIEND(Integer.valueOf(0)), 
    @SerializedName("1")
    OUTCOMING_REQUEST(Integer.valueOf(1)), 
    @SerializedName("2")
    INCOMING_REQUEST(Integer.valueOf(2)), 
    @SerializedName("3")
    IS_FRIEND(Integer.valueOf(3));
    
    private final Integer value;
    
    private FriendStatusStatus(final Integer value) {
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
