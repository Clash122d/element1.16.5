// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupFullMemberStatus implements EnumParam<Integer>
{
    @SerializedName("0")
    NOT_A_MEMBER(Integer.valueOf(0)), 
    @SerializedName("1")
    MEMBER(Integer.valueOf(1)), 
    @SerializedName("2")
    NOT_SURE(Integer.valueOf(2)), 
    @SerializedName("3")
    DECLINED(Integer.valueOf(3)), 
    @SerializedName("4")
    HAS_SENT_A_REQUEST(Integer.valueOf(4)), 
    @SerializedName("5")
    INVITED(Integer.valueOf(5));
    
    private final Integer value;
    
    private GroupFullMemberStatus(final Integer value) {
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
