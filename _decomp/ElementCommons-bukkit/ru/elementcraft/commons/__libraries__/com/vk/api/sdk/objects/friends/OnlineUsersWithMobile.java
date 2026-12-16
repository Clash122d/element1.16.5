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

public class OnlineUsersWithMobile implements Validable
{
    @SerializedName("online")
    @Required
    private List<Long> online;
    @SerializedName("online_mobile")
    @Required
    private List<Long> onlineMobile;
    @SerializedName("total_count")
    private Integer totalCount;
    
    public List<Long> getOnline() {
        return this.online;
    }
    
    public OnlineUsersWithMobile setOnline(final List<Long> online) {
        this.online = online;
        return this;
    }
    
    public List<Long> getOnlineMobile() {
        return this.onlineMobile;
    }
    
    public OnlineUsersWithMobile setOnlineMobile(final List<Long> onlineMobile) {
        this.onlineMobile = onlineMobile;
        return this;
    }
    
    public Integer getTotalCount() {
        return this.totalCount;
    }
    
    public OnlineUsersWithMobile setTotalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.online, this.onlineMobile, this.totalCount);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OnlineUsersWithMobile onlineUsersWithMobile = (OnlineUsersWithMobile)o;
        return Objects.equals(this.onlineMobile, onlineUsersWithMobile.onlineMobile) && Objects.equals(this.totalCount, onlineUsersWithMobile.totalCount) && Objects.equals(this.online, onlineUsersWithMobile.online);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OnlineUsersWithMobile{");
        sb.append("onlineMobile=").append(this.onlineMobile);
        sb.append(", totalCount=").append(this.totalCount);
        sb.append(", online=").append(this.online);
        sb.append('}');
        return sb.toString();
    }
}
