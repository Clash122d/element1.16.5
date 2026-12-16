// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetConversationMembers implements Validable
{
    @SerializedName("chat_restrictions")
    private ChatRestrictions chatRestrictions;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<ConversationMember> items;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public ChatRestrictions getChatRestrictions() {
        return this.chatRestrictions;
    }
    
    public GetConversationMembers setChatRestrictions(final ChatRestrictions chatRestrictions) {
        this.chatRestrictions = chatRestrictions;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetConversationMembers setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetConversationMembers setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<ConversationMember> getItems() {
        return this.items;
    }
    
    public GetConversationMembers setItems(final List<ConversationMember> items) {
        this.items = items;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetConversationMembers setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chatRestrictions, this.count, this.profiles, this.groups, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetConversationMembers getConversationMembers = (GetConversationMembers)o;
        return Objects.equals(this.count, getConversationMembers.count) && Objects.equals(this.profiles, getConversationMembers.profiles) && Objects.equals(this.groups, getConversationMembers.groups) && Objects.equals(this.chatRestrictions, getConversationMembers.chatRestrictions) && Objects.equals(this.items, getConversationMembers.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetConversationMembers{");
        sb.append("count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", chatRestrictions=").append(this.chatRestrictions);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
