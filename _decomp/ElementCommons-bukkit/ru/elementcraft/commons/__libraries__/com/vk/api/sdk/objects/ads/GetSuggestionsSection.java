// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetSuggestionsSection implements EnumParam<String>
{
    @SerializedName("browsers")
    BROWSERS("browsers"), 
    @SerializedName("cities")
    CITIES("cities"), 
    @SerializedName("cities_regions")
    CITIES_REGIONS("cities_regions"), 
    @SerializedName("countries")
    COUNTRIES("countries"), 
    @SerializedName("districts")
    DISTRICTS("districts"), 
    @SerializedName("group_types")
    GROUP_TYPES("group_types"), 
    @SerializedName("interest_categories")
    INTEREST_CATEGORIES("interest_categories"), 
    @SerializedName("interest_categories_v2")
    INTEREST_CATEGORIES_V2("interest_categories_v2"), 
    @SerializedName("interests")
    INTERESTS("interests"), 
    @SerializedName("operators")
    OPERATORS("operators"), 
    @SerializedName("positions")
    POSITIONS("positions"), 
    @SerializedName("price_lists")
    PRICE_LISTS("price_lists"), 
    @SerializedName("regions")
    REGIONS("regions"), 
    @SerializedName("religions")
    RELIGIONS("religions"), 
    @SerializedName("schools")
    SCHOOLS("schools"), 
    @SerializedName("stations")
    STATIONS("stations"), 
    @SerializedName("streets")
    STREETS("streets"), 
    @SerializedName("user_browsers")
    USER_BROWSERS("user_browsers"), 
    @SerializedName("user_devices")
    USER_DEVICES("user_devices"), 
    @SerializedName("user_operating_systems")
    USER_OPERATING_SYSTEMS("user_operating_systems"), 
    @SerializedName("user_os")
    USER_OS("user_os");
    
    private final String value;
    
    private GetSuggestionsSection(final String value) {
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
