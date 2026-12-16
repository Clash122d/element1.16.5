// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Geo implements Validable
{
    @SerializedName("coordinates")
    private String coordinates;
    @SerializedName("showmap")
    private Integer showmap;
    @SerializedName("type")
    private GeoType type;
    
    public String getCoordinates() {
        return this.coordinates;
    }
    
    public Geo setCoordinates(final String coordinates) {
        this.coordinates = coordinates;
        return this;
    }
    
    public Integer getShowmap() {
        return this.showmap;
    }
    
    public Geo setShowmap(final Integer showmap) {
        this.showmap = showmap;
        return this;
    }
    
    public GeoType getType() {
        return this.type;
    }
    
    public Geo setType(final GeoType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.showmap, this.coordinates, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Geo geo = (Geo)o;
        return Objects.equals(this.showmap, geo.showmap) && Objects.equals(this.coordinates, geo.coordinates) && Objects.equals(this.type, geo.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Geo{");
        sb.append("showmap=").append(this.showmap);
        sb.append(", coordinates='").append(this.coordinates).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
