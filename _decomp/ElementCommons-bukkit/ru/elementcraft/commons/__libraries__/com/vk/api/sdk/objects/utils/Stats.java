// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Stats implements Validable
{
    @SerializedName("timestamp")
    private Integer timestamp;
    @SerializedName("views")
    private Integer views;
    
    public Integer getTimestamp() {
        return this.timestamp;
    }
    
    public Stats setTimestamp(final Integer timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public Stats setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.views, this.timestamp);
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
        return Objects.equals(this.views, stats.views) && Objects.equals(this.timestamp, stats.timestamp);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Stats{");
        sb.append("views=").append(this.views);
        sb.append(", timestamp=").append(this.timestamp);
        sb.append('}');
        return sb.toString();
    }
}
