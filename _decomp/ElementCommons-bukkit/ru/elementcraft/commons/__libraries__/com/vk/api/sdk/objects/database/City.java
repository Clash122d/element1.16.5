// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BaseObject;

public class City extends BaseObject implements Validable
{
    @SerializedName("area")
    private String area;
    @SerializedName("important")
    private BoolInt important;
    @SerializedName("region")
    private String region;
    
    public String getArea() {
        return this.area;
    }
    
    public City setArea(final String area) {
        this.area = area;
        return this;
    }
    
    public boolean isImportant() {
        return this.important == BoolInt.YES;
    }
    
    public BoolInt getImportant() {
        return this.important;
    }
    
    public String getRegion() {
        return this.region;
    }
    
    public City setRegion(final String region) {
        this.region = region;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.area, this.important, this.region);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final City city = (City)o;
        return Objects.equals(this.area, city.area) && Objects.equals(this.important, city.important) && Objects.equals(this.region, city.region);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("City{");
        sb.append("area='").append(this.area).append("'");
        sb.append(", important=").append(this.important);
        sb.append(", region='").append(this.region).append("'");
        sb.append('}');
        return sb.toString();
    }
}
