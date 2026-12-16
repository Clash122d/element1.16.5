// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetStatisticsIdsType implements EnumParam<String>
{
    @SerializedName("ad")
    AD("ad"), 
    @SerializedName("campaign")
    CAMPAIGN("campaign"), 
    @SerializedName("client")
    CLIENT("client"), 
    @SerializedName("office")
    OFFICE("office");
    
    private final String value;
    
    private GetStatisticsIdsType(final String value) {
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
