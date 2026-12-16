// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupMarketCurrency implements EnumParam<Integer>
{
    @SerializedName("643")
    RUSSIAN_RUBLES(Integer.valueOf(643)), 
    @SerializedName("980")
    UKRAINIAN_HRYVNIA(Integer.valueOf(980)), 
    @SerializedName("398")
    KAZAKH_TENGE(Integer.valueOf(398)), 
    @SerializedName("978")
    EURO(Integer.valueOf(978)), 
    @SerializedName("840")
    US_DOLLARS(Integer.valueOf(840));
    
    private final Integer value;
    
    private GroupMarketCurrency(final Integer value) {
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
