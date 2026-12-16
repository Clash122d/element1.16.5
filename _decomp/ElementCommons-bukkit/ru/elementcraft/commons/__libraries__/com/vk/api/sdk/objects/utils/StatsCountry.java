// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsCountry implements Validable
{
    @SerializedName("country_id")
    private Integer countryId;
    @SerializedName("views")
    private Integer views;
    
    public Integer getCountryId() {
        return this.countryId;
    }
    
    public StatsCountry setCountryId(final Integer countryId) {
        this.countryId = countryId;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public StatsCountry setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.countryId, this.views);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatsCountry statsCountry = (StatsCountry)o;
        return Objects.equals(this.countryId, statsCountry.countryId) && Objects.equals(this.views, statsCountry.views);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsCountry{");
        sb.append("countryId=").append(this.countryId);
        sb.append(", views=").append(this.views);
        sb.append('}');
        return sb.toString();
    }
}
