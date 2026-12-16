// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.ConversationWithMessage;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetConversationsResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<ConversationWithMessage> items;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    @SerializedName("unread_count")
    private Integer unreadCount;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetConversationsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetConversationsResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<ConversationWithMessage> getItems() {
        return this.items;
    }
    
    public GetConversationsResponse setItems(final List<ConversationWithMessage> items) {
        this.items = items;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetConversationsResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public Integer getUnreadCount() {
        return this.unreadCount;
    }
    
    public GetConversationsResponse setUnreadCount(final Integer unreadCount) {
        this.unreadCount = unreadCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.profiles, this.unreadCount, this.groups, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetConversationsResponse getConversationsResponse = (GetConversationsResponse)o;
        return Objects.equals(this.unreadCount, getConversationsResponse.unreadCount) && Objects.equals(this.count, getConversationsResponse.count) && Objects.equals(this.profiles, getConversationsResponse.profiles) && Objects.equals(this.groups, getConversationsResponse.groups) && Objects.equals(this.items, getConversationsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetConversationsResponse{");
        sb.append("unreadCount=").append(this.unreadCount);
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
