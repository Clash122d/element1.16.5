// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.User;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.Leaderboard;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetLeaderboardExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<Leaderboard> items;
    @SerializedName("profiles")
    private List<User> profiles;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetLeaderboardExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Leaderboard> getItems() {
        return this.items;
    }
    
    public GetLeaderboardExtendedResponse setItems(final List<Leaderboard> items) {
        this.items = items;
        return this;
    }
    
    public List<User> getProfiles() {
        return this.profiles;
    }
    
    public GetLeaderboardExtendedResponse setProfiles(final List<User> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.profiles, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetLeaderboardExtendedResponse getLeaderboardExtendedResponse = (GetLeaderboardExtendedResponse)o;
        return Objects.equals(this.count, getLeaderboardExtendedResponse.count) && Objects.equals(this.profiles, getLeaderboardExtendedResponse.profiles) && Objects.equals(this.items, getLeaderboardExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetLeaderboardExtendedResponse{");
        sb.append("count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
