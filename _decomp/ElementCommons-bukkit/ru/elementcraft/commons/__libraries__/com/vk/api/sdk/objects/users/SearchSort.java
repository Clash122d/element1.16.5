// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SearchSort implements EnumParam<Integer>
{
    @SerializedName("0")
    BY_RATING(Integer.valueOf(0)), 
    @SerializedName("1")
    BY_DATE_REGISTERED(Integer.valueOf(1));
    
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
