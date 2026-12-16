// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Station implements Validable
{
    @SerializedName("city_id")
    private Integer cityId;
    @SerializedName("color")
    private String color;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    
    public Integer getCityId() {
        return this.cityId;
    }
    
    public Station setCityId(final Integer cityId) {
        this.cityId = cityId;
        return this;
    }
    
    public String getColor() {
        return this.color;
    }
    
    public Station setColor(final String color) {
        this.color = color;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Station setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Station setName(final String name) {
        this.name = name;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.color, this.name, this.id, this.cityId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Station station = (Station)o;
        return Objects.equals(this.color, station.color) && Objects.equals(this.name, station.name) && Objects.equals(this.id, station.id) && Objects.equals(this.cityId, station.cityId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Station{");
        sb.append("color='").append(this.color).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", cityId=").append(this.cityId);
        sb.append('}');
        return sb.toString();
    }
}
