// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class FloodStatsByUserItem implements Validable
{
    @SerializedName("requests_count")
    @Required
    private Integer requestsCount;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getRequestsCount() {
        return this.requestsCount;
    }
    
    public FloodStatsByUserItem setRequestsCount(final Integer requestsCount) {
        this.requestsCount = requestsCount;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public FloodStatsByUserItem setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.requestsCount, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FloodStatsByUserItem floodStatsByUserItem = (FloodStatsByUserItem)o;
        return Objects.equals(this.requestsCount, floodStatsByUserItem.requestsCount) && Objects.equals(this.userId, floodStatsByUserItem.userId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("FloodStatsByUserItem{");
        sb.append("requestsCount=").append(this.requestsCount);
        sb.append(", userId=").append(this.userId);
        sb.append('}');
        return sb.toString();
    }
}
