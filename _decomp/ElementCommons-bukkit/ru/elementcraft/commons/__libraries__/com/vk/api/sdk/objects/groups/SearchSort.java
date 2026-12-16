// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SearchSort implements EnumParam<Integer>
{
    @SerializedName("0")
    DEFAULT(Integer.valueOf(0)), 
    @SerializedName("1")
    GROWTH(Integer.valueOf(1)), 
    @SerializedName("2")
    ATTENDANCE(Integer.valueOf(2)), 
    @SerializedName("3")
    LIKES(Integer.valueOf(3)), 
    @SerializedName("4")
    COMMENTS(Integer.valueOf(4)), 
    @SerializedName("5")
    ENTRIES(Integer.valueOf(5)), 
    @SerializedName("6")
    MEMBERS(Integer.valueOf(6));
    
    private final Integer value;
    
    private SearchSort(final Integer value) {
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
