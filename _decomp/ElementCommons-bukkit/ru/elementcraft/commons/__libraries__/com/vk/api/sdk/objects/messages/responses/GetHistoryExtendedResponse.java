// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Message;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Conversation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetHistoryExtendedResponse implements Validable
{
    @SerializedName("conversations")
    private List<Conversation> conversations;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<Message> items;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public List<Conversation> getConversations() {
        return this.conversations;
    }
    
    public GetHistoryExtendedResponse setConversations(final List<Conversation> conversations) {
        this.conversations = conversations;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetHistoryExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetHistoryExtendedResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<Message> getItems() {
        return this.items;
    }
    
    public GetHistoryExtendedResponse setItems(final List<Message> items) {
        this.items = items;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetHistoryExtendedResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.profiles, this.groups, this.conversations, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetHistoryExtendedResponse getHistoryExtendedResponse = (GetHistoryExtendedResponse)o;
        return Objects.equals(this.count, getHistoryExtendedResponse.count) && Objects.equals(this.profiles, getHistoryExtendedResponse.profiles) && Objects.equals(this.groups, getHistoryExtendedResponse.groups) && Objects.equals(this.conversations, getHistoryExtendedResponse.conversations) && Objects.equals(this.items, getHistoryExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetHistoryExtendedResponse{");
        sb.append("count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", conversations=").append(this.conversations);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
