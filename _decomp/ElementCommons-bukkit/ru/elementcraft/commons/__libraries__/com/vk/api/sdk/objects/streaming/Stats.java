// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Stats implements Validable
{
    @SerializedName("event_type")
    @Required
    private StatsEventType eventType;
    @SerializedName("stats")
    @Required
    private List<StatsPoint> stats;
    
    public StatsEventType getEventType() {
        return this.eventType;
    }
    
    public Stats setEventType(final StatsEventType eventType) {
        this.eventType = eventType;
        return this;
    }
    
    public List<StatsPoint> getStats() {
        return this.stats;
    }
    
    public Stats setStats(final List<StatsPoint> stats) {
        this.stats = stats;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.stats, this.eventType);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Stats stats = (Stats)o;
        return Objects.equals(this.eventType, stats.eventType) && Objects.equals(stats, stats.stats);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Stats{");
        sb.append("eventType='").append(this.eventType).append("'");
        sb.append(", stats=").append(this.stats);
        sb.append('}');
        return sb.toString();
    }
}
