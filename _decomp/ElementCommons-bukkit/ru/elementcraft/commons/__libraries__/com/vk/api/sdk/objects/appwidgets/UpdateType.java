// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum UpdateType implements EnumParam<String>
{
    @SerializedName("compact_list")
    COMPACT_LIST("compact_list"), 
    @SerializedName("cover_list")
    COVER_LIST("cover_list"), 
    @SerializedName("donation")
    DONATION("donation"), 
    @SerializedName("list")
    LIST("list"), 
    @SerializedName("match")
    MATCH("match"), 
    @SerializedName("matches")
    MATCHES("matches"), 
    @SerializedName("table")
    TABLE("table"), 
    @SerializedName("text")
    TEXT("text"), 
    @SerializedName("tiles")
    TILES("tiles");
    
    private final String value;
    
    private UpdateType(final String value) {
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
