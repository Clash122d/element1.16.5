// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.MessagesArray;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Conversation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetImportantMessagesExtendedResponse implements Validable
{
    @SerializedName("conversations")
    private List<Conversation> conversations;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("messages")
    @Required
    private MessagesArray messages;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public List<Conversation> getConversations() {
        return this.conversations;
    }
    
    public GetImportantMessagesExtendedResponse setConversations(final List<Conversation> conversations) {
        this.conversations = conversations;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetImportantMessagesExtendedResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public MessagesArray getMessages() {
        return this.messages;
    }
    
    public GetImportantMessagesExtendedResponse setMessages(final MessagesArray messages) {
        this.messages = messages;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetImportantMessagesExtendedResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.profiles, this.groups, this.messages, this.conversations);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetImportantMessagesExtendedResponse getImportantMessagesExtendedResponse = (GetImportantMessagesExtendedResponse)o;
        return Objects.equals(this.profiles, getImportantMessagesExtendedResponse.profiles) && Objects.equals(this.groups, getImportantMessagesExtendedResponse.groups) && Objects.equals(this.messages, getImportantMessagesExtendedResponse.messages) && Objects.equals(this.conversations, getImportantMessagesExtendedResponse.conversations);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetImportantMessagesExtendedResponse{");
        sb.append("profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", messages=").append(this.messages);
        sb.append(", conversations=").append(this.conversations);
        sb.append('}');
        return sb.toString();
    }
}
