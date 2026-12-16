// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.City;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCitiesResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<City> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetCitiesResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<City> getItems() {
        return this.items;
    }
    
    public GetCitiesResponse setItems(final List<City> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCitiesResponse getCitiesResponse = (GetCitiesResponse)o;
        return Objects.equals(this.count, getCitiesResponse.count) && Objects.equals(this.items, getCitiesResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCitiesResponse{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
