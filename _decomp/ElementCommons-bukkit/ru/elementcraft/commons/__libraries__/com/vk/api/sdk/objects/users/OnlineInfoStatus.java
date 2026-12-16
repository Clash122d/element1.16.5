// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum OnlineInfoStatus implements EnumParam<String>
{
    @SerializedName("recently")
    RECENTLY("recently"), 
    @SerializedName("last_week")
    LAST_WEEK("last_week"), 
    @SerializedName("last_month")
    LAST_MONTH("last_month"), 
    @SerializedName("long_ago")
    LONG_AGO("long_ago"), 
    @SerializedName("not_show")
    NOT_SHOW("not_show");
    
    private final String value;
    
    private OnlineInfoStatus(final String value) {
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
