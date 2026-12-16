// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsPoint implements Validable
{
    @SerializedName("timestamp")
    @Required
    private Long timestamp;
    @SerializedName("value")
    @Required
    private Integer value;
    
    public Long getTimestamp() {
        return this.timestamp;
    }
    
    public StatsPoint setTimestamp(final Long timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    
    public Integer getValue() {
        return this.value;
    }
    
    public StatsPoint setValue(final Integer value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value, this.timestamp);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatsPoint statsPoint = (StatsPoint)o;
        return Objects.equals(this.value, statsPoint.value) && Objects.equals(this.timestamp, statsPoint.timestamp);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsPoint{");
        sb.append("value=").append(this.value);
        sb.append(", timestamp=").append(this.timestamp);
        sb.append('}');
        return sb.toString();
    }
}
