// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SearchSort implements EnumParam<Integer>
{
    @SerializedName("1")
    DURATION(Integer.valueOf(1)), 
    @SerializedName("2")
    RELEVANCE(Integer.valueOf(2)), 
    @SerializedName("0")
    DATE_ADDED(Integer.valueOf(0));
    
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
