// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ItemDigestFullItemInnerType implements EnumParam<String>
{
    @SerializedName("newsfeed_item_digest_full_item")
    NEWSFEED_ITEM_DIGEST_FULL_ITEM("newsfeed_item_digest_full_item");
    
    private final String value;
    
    private ItemDigestFullItemInnerType(final String value) {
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
