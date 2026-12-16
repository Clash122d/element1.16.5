// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.Group;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetBannedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<Group> groups;
    @SerializedName("items")
    @Required
    private List<Long> items;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetBannedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Group> getGroups() {
        return this.groups;
    }
    
    public GetBannedResponse setGroups(final List<Group> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<Long> getItems() {
        return this.items;
    }
    
    public GetBannedResponse setItems(final List<Long> items) {
        this.items = items;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetBannedResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.profiles, this.groups, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetBannedResponse getBannedResponse = (GetBannedResponse)o;
        return Objects.equals(this.count, getBannedResponse.count) && Objects.equals(this.profiles, getBannedResponse.profiles) && Objects.equals(this.groups, getBannedResponse.groups) && Objects.equals(this.items, getBannedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetBannedResponse{");
        sb.append("count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
