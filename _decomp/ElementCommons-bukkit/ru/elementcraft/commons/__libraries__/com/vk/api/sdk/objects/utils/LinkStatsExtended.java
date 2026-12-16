// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkStatsExtended implements Validable
{
    @SerializedName("key")
    private String key;
    @SerializedName("stats")
    private List<StatsExtended> stats;
    
    public String getKey() {
        return this.key;
    }
    
    public LinkStatsExtended setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public List<StatsExtended> getStats() {
        return this.stats;
    }
    
    public LinkStatsExtended setStats(final List<StatsExtended> stats) {
        this.stats = stats;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.stats, this.key);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkStatsExtended linkStatsExtended = (LinkStatsExtended)o;
        return Objects.equals(this.stats, linkStatsExtended.stats) && Objects.equals(this.key, linkStatsExtended.key);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkStatsExtended{");
        sb.append("stats=").append(this.stats);
        sb.append(", key='").append(this.key).append("'");
        sb.append('}');
        return sb.toString();
    }
}
