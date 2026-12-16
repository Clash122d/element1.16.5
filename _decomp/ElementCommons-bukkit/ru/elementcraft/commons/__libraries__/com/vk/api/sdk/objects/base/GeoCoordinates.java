// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GeoCoordinates implements Validable
{
    @SerializedName("latitude")
    @Required
    private Number latitude;
    @SerializedName("longitude")
    @Required
    private Number longitude;
    
    public Number getLatitude() {
        return this.latitude;
    }
    
    public GeoCoordinates setLatitude(final Number latitude) {
        this.latitude = latitude;
        return this;
    }
    
    public Number getLongitude() {
        return this.longitude;
    }
    
    public GeoCoordinates setLongitude(final Number longitude) {
        this.longitude = longitude;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.latitude, this.longitude);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GeoCoordinates geoCoordinates = (GeoCoordinates)o;
        return Objects.equals(this.latitude, geoCoordinates.latitude) && Objects.equals(this.longitude, geoCoordinates.longitude);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GeoCoordinates{");
        sb.append("latitude=").append(this.latitude);
        sb.append(", longitude=").append(this.longitude);
        sb.append('}');
        return sb.toString();
    }
}
