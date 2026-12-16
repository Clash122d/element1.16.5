// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SearchItemsBasicSortDirection implements EnumParam<Integer>
{
    @SerializedName("0")
    _0(Integer.valueOf(0)), 
    @SerializedName("1")
    _1(Integer.valueOf(1));
    
    private final Integer value;
    
    private SearchItemsBasicSortDirection(final Integer value) {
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
