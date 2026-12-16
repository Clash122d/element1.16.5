// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OnlineUsers implements Validable
{
    @SerializedName("online")
    @Required
    private List<Long> online;
    @SerializedName("total_count")
    private Integer totalCount;
    
    public List<Long> getOnline() {
        return this.online;
    }
    
    public OnlineUsers setOnline(final List<Long> online) {
        this.online = online;
        return this;
    }
    
    public Integer getTotalCount() {
        return this.totalCount;
    }
    
    public OnlineUsers setTotalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.online, this.totalCount);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OnlineUsers onlineUsers = (OnlineUsers)o;
        return Objects.equals(this.totalCount, onlineUsers.totalCount) && Objects.equals(this.online, onlineUsers.online);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OnlineUsers{");
        sb.append("totalCount=").append(this.totalCount);
        sb.append(", online=").append(this.online);
        sb.append('}');
        return sb.toString();
    }
}
