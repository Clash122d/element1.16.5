// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Country;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.City;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GlobalSearchFilters implements Validable
{
    @SerializedName("city")
    private City city;
    @SerializedName("country")
    private Country country;
    
    public City getCity() {
        return this.city;
    }
    
    public GlobalSearchFilters setCity(final City city) {
        this.city = city;
        return this;
    }
    
    public Country getCountry() {
        return this.country;
    }
    
    public GlobalSearchFilters setCountry(final Country country) {
        this.country = country;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.country, this.city);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GlobalSearchFilters globalSearchFilters = (GlobalSearchFilters)o;
        return Objects.equals(this.country, globalSearchFilters.country) && Objects.equals(this.city, globalSearchFilters.city);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GlobalSearchFilters{");
        sb.append("country=").append(this.country);
        sb.append(", city=").append(this.city);
        sb.append('}');
        return sb.toString();
    }
}
