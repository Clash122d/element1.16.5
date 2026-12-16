// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UsersArray;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupsArray;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetSubscriptionsResponse implements Validable
{
    @SerializedName("groups")
    @Required
    private GroupsArray groups;
    @SerializedName("users")
    @Required
    private UsersArray users;
    
    public GroupsArray getGroups() {
        return this.groups;
    }
    
    public GetSubscriptionsResponse setGroups(final GroupsArray groups) {
        this.groups = groups;
        return this;
    }
    
    public UsersArray getUsers() {
        return this.users;
    }
    
    public GetSubscriptionsResponse setUsers(final UsersArray users) {
        this.users = users;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.groups, this.users);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetSubscriptionsResponse getSubscriptionsResponse = (GetSubscriptionsResponse)o;
        return Objects.equals(this.groups, getSubscriptionsResponse.groups) && Objects.equals(this.users, getSubscriptionsResponse.users);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetSubscriptionsResponse{");
        sb.append("groups=").append(this.groups);
        sb.append(", users=").append(this.users);
        sb.append('}');
        return sb.toString();
    }
}
