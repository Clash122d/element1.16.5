// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Military implements Validable
{
    @SerializedName("from")
    private Integer from;
    @SerializedName("id")
    private Integer id;
    @SerializedName("unit")
    @Required
    private String unit;
    @SerializedName("unit_id")
    @Required
    private Integer unitId;
    @SerializedName("until")
    private Integer until;
    
    public Integer getFrom() {
        return this.from;
    }
    
    public Military setFrom(final Integer from) {
        this.from = from;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Military setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getUnit() {
        return this.unit;
    }
    
    public Military setUnit(final String unit) {
        this.unit = unit;
        return this;
    }
    
    public Integer getUnitId() {
        return this.unitId;
    }
    
    public Military setUnitId(final Integer unitId) {
        this.unitId = unitId;
        return this;
    }
    
    public Integer getUntil() {
        return this.until;
    }
    
    public Military setUntil(final Integer until) {
        this.until = until;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.unit, this.unitId, this.from, this.until, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Military military = (Military)o;
        return Objects.equals(this.unit, military.unit) && Objects.equals(this.from, military.from) && Objects.equals(this.until, military.until) && Objects.equals(this.id, military.id) && Objects.equals(this.unitId, military.unitId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Military{");
        sb.append("unit='").append(this.unit).append("'");
        sb.append(", from=").append(this.from);
        sb.append(", until=").append(this.until);
        sb.append(", id=").append(this.id);
        sb.append(", unitId=").append(this.unitId);
        sb.append('}');
        return sb.toString();
    }
}
