// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Stats implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("stats")
    private List<StatsFormat> stats;
    @SerializedName("type")
    private ObjectType type;
    @SerializedName("views_times")
    private StatsViewsTimes viewsTimes;
    
    public Integer getId() {
        return this.id;
    }
    
    public Stats setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public List<StatsFormat> getStats() {
        return this.stats;
    }
    
    public Stats setStats(final List<StatsFormat> stats) {
        this.stats = stats;
        return this;
    }
    
    public ObjectType getType() {
        return this.type;
    }
    
    public Stats setType(final ObjectType type) {
        this.type = type;
        return this;
    }
    
    public StatsViewsTimes getViewsTimes() {
        return this.viewsTimes;
    }
    
    public Stats setViewsTimes(final StatsViewsTimes viewsTimes) {
        this.viewsTimes = viewsTimes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.stats, this.id, this.type, this.viewsTimes);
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
        return Objects.equals(stats, stats.stats) && Objects.equals(this.viewsTimes, stats.viewsTimes) && Objects.equals(this.id, stats.id) && Objects.equals(this.type, stats.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Stats{");
        sb.append("stats=").append(this.stats);
        sb.append(", viewsTimes=").append(this.viewsTimes);
        sb.append(", id=").append(this.id);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
