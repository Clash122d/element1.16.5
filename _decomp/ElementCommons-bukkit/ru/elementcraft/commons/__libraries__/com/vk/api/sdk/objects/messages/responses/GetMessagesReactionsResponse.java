// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.ReactionCountersResponseItem;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetMessagesReactionsResponse implements Validable
{
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<ReactionCountersResponseItem> items;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetMessagesReactionsResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<ReactionCountersResponseItem> getItems() {
        return this.items;
    }
    
    public GetMessagesReactionsResponse setItems(final List<ReactionCountersResponseItem> items) {
        this.items = items;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetMessagesReactionsResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.profiles, this.groups, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetMessagesReactionsResponse getMessagesReactionsResponse = (GetMessagesReactionsResponse)o;
        return Objects.equals(this.profiles, getMessagesReactionsResponse.profiles) && Objects.equals(this.groups, getMessagesReactionsResponse.groups) && Objects.equals(this.items, getMessagesReactionsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetMessagesReactionsResponse{");
        sb.append("profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
