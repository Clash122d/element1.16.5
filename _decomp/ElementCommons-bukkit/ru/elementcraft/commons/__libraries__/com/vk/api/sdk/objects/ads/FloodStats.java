// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class FloodStats implements Validable
{
    @SerializedName("left")
    @Required
    private Integer left;
    @SerializedName("refresh")
    @Required
    private Integer refresh;
    @SerializedName("stats_by_user")
    private List<FloodStatsByUserItem> statsByUser;
    
    public Integer getLeft() {
        return this.left;
    }
    
    public FloodStats setLeft(final Integer left) {
        this.left = left;
        return this;
    }
    
    public Integer getRefresh() {
        return this.refresh;
    }
    
    public FloodStats setRefresh(final Integer refresh) {
        this.refresh = refresh;
        return this;
    }
    
    public List<FloodStatsByUserItem> getStatsByUser() {
        return this.statsByUser;
    }
    
    public FloodStats setStatsByUser(final List<FloodStatsByUserItem> statsByUser) {
        this.statsByUser = statsByUser;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.left, this.statsByUser, this.refresh);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FloodStats floodStats = (FloodStats)o;
        return Objects.equals(this.left, floodStats.left) && Objects.equals(this.statsByUser, floodStats.statsByUser) && Objects.equals(this.refresh, floodStats.refresh);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("FloodStats{");
        sb.append("left=").append(this.left);
        sb.append(", statsByUser=").append(this.statsByUser);
        sb.append(", refresh=").append(this.refresh);
        sb.append('}');
        return sb.toString();
    }
}
