// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsExtended implements Validable
{
    @SerializedName("cities")
    private List<StatsCity> cities;
    @SerializedName("countries")
    private List<StatsCountry> countries;
    @SerializedName("sex_age")
    private List<StatsSexAge> sexAge;
    @SerializedName("timestamp")
    private Integer timestamp;
    @SerializedName("views")
    private Integer views;
    
    public List<StatsCity> getCities() {
        return this.cities;
    }
    
    public StatsExtended setCities(final List<StatsCity> cities) {
        this.cities = cities;
        return this;
    }
    
    public List<StatsCountry> getCountries() {
        return this.countries;
    }
    
    public StatsExtended setCountries(final List<StatsCountry> countries) {
        this.countries = countries;
        return this;
    }
    
    public List<StatsSexAge> getSexAge() {
        return this.sexAge;
    }
    
    public StatsExtended setSexAge(final List<StatsSexAge> sexAge) {
        this.sexAge = sexAge;
        return this;
    }
    
    public Integer getTimestamp() {
        return this.timestamp;
    }
    
    public StatsExtended setTimestamp(final Integer timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public StatsExtended setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.cities, this.countries, this.sexAge, this.views, this.timestamp);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatsExtended statsExtended = (StatsExtended)o;
        return Objects.equals(this.cities, statsExtended.cities) && Objects.equals(this.countries, statsExtended.countries) && Objects.equals(this.sexAge, statsExtended.sexAge) && Objects.equals(this.views, statsExtended.views) && Objects.equals(this.timestamp, statsExtended.timestamp);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsExtended{");
        sb.append("cities=").append(this.cities);
        sb.append(", countries=").append(this.countries);
        sb.append(", sexAge=").append(this.sexAge);
        sb.append(", views=").append(this.views);
        sb.append(", timestamp=").append(this.timestamp);
        sb.append('}');
        return sb.toString();
    }
}
