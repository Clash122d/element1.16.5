// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsCities extends DemographicStatsPeriodItemBase implements Validable
{
    @SerializedName("name")
    private String name;
    @SerializedName("value")
    private JsonPrimitive value;
    
    public String getName() {
        return this.name;
    }
    
    public StatsCities setName(final String name) {
        this.name = name;
        return this;
    }
    
    public JsonPrimitive getValue() {
        return this.value;
    }
    
    public StatsCities setValue(final JsonPrimitive value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatsCities statsCities = (StatsCities)o;
        return Objects.equals(this.name, statsCities.name) && Objects.equals(this.value, statsCities.value);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsCities{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", value=").append(this.value);
        sb.append('}');
        return sb.toString();
    }
}
