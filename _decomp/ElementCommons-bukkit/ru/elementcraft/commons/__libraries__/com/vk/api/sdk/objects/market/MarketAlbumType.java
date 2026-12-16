// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum MarketAlbumType implements EnumParam<Integer>
{
    @SerializedName("0")
    MARKET(Integer.valueOf(0)), 
    @SerializedName("1")
    MARKET_SERVICES(Integer.valueOf(1));
    
    private final Integer value;
    
    private MarketAlbumType(final Integer value) {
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
