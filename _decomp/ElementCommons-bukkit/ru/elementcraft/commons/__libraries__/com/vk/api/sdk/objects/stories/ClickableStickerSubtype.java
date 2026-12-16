// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ClickableStickerSubtype implements EnumParam<String>
{
    @SerializedName("market_item")
    MARKET_ITEM("market_item"), 
    @SerializedName("aliexpress_product")
    ALIEXPRESS_PRODUCT("aliexpress_product");
    
    private final String value;
    
    private ClickableStickerSubtype(final String value) {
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
