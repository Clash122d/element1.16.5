// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Occupation implements Validable
{
    @SerializedName("city_id")
    private Integer cityId;
    @SerializedName("graduate_year")
    private Integer graduateYear;
    @SerializedName("id")
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("type")
    private OccupationType type;
    
    public Integer getCityId() {
        return this.cityId;
    }
    
    public Occupation setCityId(final Integer cityId) {
        this.cityId = cityId;
        return this;
    }
    
    public Integer getGraduateYear() {
        return this.graduateYear;
    }
    
    public Occupation setGraduateYear(final Integer graduateYear) {
        this.graduateYear = graduateYear;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Occupation setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Occupation setName(final String name) {
        this.name = name;
        return this;
    }
    
    public OccupationType getType() {
        return this.type;
    }
    
    public Occupation setType(final OccupationType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.graduateYear, this.id, this.cityId, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Occupation occupation = (Occupation)o;
        return Objects.equals(this.graduateYear, occupation.graduateYear) && Objects.equals(this.name, occupation.name) && Objects.equals(this.id, occupation.id) && Objects.equals(this.type, occupation.type) && Objects.equals(this.cityId, occupation.cityId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Occupation{");
        sb.append("graduateYear=").append(this.graduateYear);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", type='").append(this.type).append("'");
        sb.append(", cityId=").append(this.cityId);
        sb.append('}');
        return sb.toString();
    }
}
