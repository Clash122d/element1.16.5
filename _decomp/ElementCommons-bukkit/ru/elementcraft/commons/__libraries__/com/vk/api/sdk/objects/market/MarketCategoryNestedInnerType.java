// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum MarketCategoryNestedInnerType implements EnumParam<String>
{
    @SerializedName("market_market_category_nested")
    MARKET_MARKET_CATEGORY_NESTED("market_market_category_nested");
    
    private final String value;
    
    private MarketCategoryNestedInnerType(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toLowerCase();
    }
}
