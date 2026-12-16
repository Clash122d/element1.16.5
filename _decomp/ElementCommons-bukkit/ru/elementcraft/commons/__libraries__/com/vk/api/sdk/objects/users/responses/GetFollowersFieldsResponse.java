// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetFollowersFieldsResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("friends_count")
    private Integer friendsCount;
    @SerializedName("items")
    @Required
    private List<UserFull> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetFollowersFieldsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getFriendsCount() {
        return this.friendsCount;
    }
    
    public GetFollowersFieldsResponse setFriendsCount(final Integer friendsCount) {
        this.friendsCount = friendsCount;
        return this;
    }
    
    public List<UserFull> getItems() {
        return this.items;
    }
    
    public GetFollowersFieldsResponse setItems(final List<UserFull> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.friendsCount, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetFollowersFieldsResponse getFollowersFieldsResponse = (GetFollowersFieldsResponse)o;
        return Objects.equals(this.friendsCount, getFollowersFieldsResponse.friendsCount) && Objects.equals(this.count, getFollowersFieldsResponse.count) && Objects.equals(this.items, getFollowersFieldsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetFollowersFieldsResponse{");
        sb.append("friendsCount=").append(this.friendsCount);
        sb.append(", count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
