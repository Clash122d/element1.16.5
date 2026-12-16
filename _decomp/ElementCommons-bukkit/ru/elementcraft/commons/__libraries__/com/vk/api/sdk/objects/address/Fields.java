// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.address;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum Fields implements EnumParam<String>
{
    @SerializedName("id")
    ID("id"), 
    @SerializedName("title")
    TITLE("title"), 
    @SerializedName("address")
    ADDRESS("address"), 
    @SerializedName("additional_address")
    ADDITIONAL_ADDRESS("additional_address"), 
    @SerializedName("country_id")
    COUNTRY_ID("country_id"), 
    @SerializedName("city_id")
    CITY_ID("city_id"), 
    @SerializedName("city")
    CITY("city"), 
    @SerializedName("metro_station_id")
    METRO_STATION_ID("metro_station_id"), 
    @SerializedName("metro_station")
    METRO_STATION("metro_station"), 
    @SerializedName("latitude")
    LATITUDE("latitude"), 
    @SerializedName("longitude")
    LONGITUDE("longitude"), 
    @SerializedName("distance")
    DISTANCE("distance"), 
    @SerializedName("work_info_status")
    WORK_INFO_STATUS("work_info_status"), 
    @SerializedName("timetable")
    TIMETABLE("timetable"), 
    @SerializedName("phone")
    PHONE("phone"), 
    @SerializedName("time_offset")
    TIME_OFFSET("time_offset");
    
    private final String value;
    
    private Fields(final String value) {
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
