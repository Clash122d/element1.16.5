// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupFullWall implements EnumParam<Integer>
{
    @SerializedName("0")
    DISABLED(Integer.valueOf(0)), 
    @SerializedName("1")
    OPEN(Integer.valueOf(1)), 
    @SerializedName("2")
    LIMITED(Integer.valueOf(2)), 
    @SerializedName("3")
    RESTRICTED(Integer.valueOf(3));
    
    private final Integer value;
    
    private GroupFullWall(final Integer value) {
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
