// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsCity implements Validable
{
    @SerializedName("city_id")
    private Integer cityId;
    @SerializedName("views")
    private Integer views;
    
    public Integer getCityId() {
        return this.cityId;
    }
    
    public StatsCity setCityId(final Integer cityId) {
        this.cityId = cityId;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public StatsCity setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.cityId, this.views);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatsCity statsCity = (StatsCity)o;
        return Objects.equals(this.views, statsCity.views) && Objects.equals(this.cityId, statsCity.cityId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsCity{");
        sb.append("views=").append(this.views);
        sb.append(", cityId=").append(this.cityId);
        sb.append('}');
        return sb.toString();
    }
}
