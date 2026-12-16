// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.GsonHolder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.CommentsItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCommentsResponse implements Validable
{
    @SerializedName("groups")
    @Required
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<JsonObject> items;
    @SerializedName("next_from")
    private String nextFrom;
    @SerializedName("profiles")
    @Required
    private List<UserFull> profiles;
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetCommentsResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<CommentsItem> getItems() {
        return this.items.stream().map(item -> new GsonHolder().getGson().fromJson(item, CommentsItem.class)).collect((Collector<? super Object, ?, List<CommentsItem>>)Collectors.toList());
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public GetCommentsResponse setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetCommentsResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.profiles, this.groups, this.nextFrom, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCommentsResponse getCommentsResponse = (GetCommentsResponse)o;
        return Objects.equals(this.nextFrom, getCommentsResponse.nextFrom) && Objects.equals(this.profiles, getCommentsResponse.profiles) && Objects.equals(this.groups, getCommentsResponse.groups) && Objects.equals(this.items, getCommentsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCommentsResponse{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
