// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetCatalogSort implements EnumParam<String>
{
    @SerializedName("create_date")
    CREATE_DATE("create_date"), 
    @SerializedName("growth_rate")
    GROWTH_RATE("growth_rate"), 
    @SerializedName("popular")
    POPULAR("popular"), 
    @SerializedName("popular_today")
    POPULAR_TODAY("popular_today"), 
    @SerializedName("popular_week")
    POPULAR_WEEK("popular_week"), 
    @SerializedName("visitors")
    VISITORS("visitors");
    
    private final String value;
    
    private GetCatalogSort(final String value) {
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
