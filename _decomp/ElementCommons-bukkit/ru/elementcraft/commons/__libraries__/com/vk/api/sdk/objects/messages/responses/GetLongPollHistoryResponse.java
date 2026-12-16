// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.LongpollMessages;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.LongpollParams;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Conversation;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Chat;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetLongPollHistoryResponse implements Validable
{
    @SerializedName("chats")
    private List<Chat> chats;
    @SerializedName("conversations")
    private List<Conversation> conversations;
    @SerializedName("credentials")
    private LongpollParams credentials;
    @SerializedName("from_pts")
    private Integer fromPts;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("history")
    private List<List<JsonPrimitive>> history;
    @SerializedName("messages")
    private LongpollMessages messages;
    @SerializedName("more")
    private Boolean more;
    @SerializedName("new_pts")
    private Integer newPts;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public List<Chat> getChats() {
        return this.chats;
    }
    
    public GetLongPollHistoryResponse setChats(final List<Chat> chats) {
        this.chats = chats;
        return this;
    }
    
    public List<Conversation> getConversations() {
        return this.conversations;
    }
    
    public GetLongPollHistoryResponse setConversations(final List<Conversation> conversations) {
        this.conversations = conversations;
        return this;
    }
    
    public LongpollParams getCredentials() {
        return this.credentials;
    }
    
    public GetLongPollHistoryResponse setCredentials(final LongpollParams credentials) {
        this.credentials = credentials;
        return this;
    }
    
    public Integer getFromPts() {
        return this.fromPts;
    }
    
    public GetLongPollHistoryResponse setFromPts(final Integer fromPts) {
        this.fromPts = fromPts;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetLongPollHistoryResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<List<JsonPrimitive>> getHistory() {
        return this.history;
    }
    
    public GetLongPollHistoryResponse setHistory(final List<List<JsonPrimitive>> history) {
        this.history = history;
        return this;
    }
    
    public LongpollMessages getMessages() {
        return this.messages;
    }
    
    public GetLongPollHistoryResponse setMessages(final LongpollMessages messages) {
        this.messages = messages;
        return this;
    }
    
    public Boolean getMore() {
        return this.more;
    }
    
    public GetLongPollHistoryResponse setMore(final Boolean more) {
        this.more = more;
        return this;
    }
    
    public Integer getNewPts() {
        return this.newPts;
    }
    
    public GetLongPollHistoryResponse setNewPts(final Integer newPts) {
        this.newPts = newPts;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetLongPollHistoryResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.newPts, this.credentials, this.more, this.fromPts, this.chats, this.profiles, this.groups, this.messages, this.history, this.conversations);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetLongPollHistoryResponse getLongPollHistoryResponse = (GetLongPollHistoryResponse)o;
        return Objects.equals(this.newPts, getLongPollHistoryResponse.newPts) && Objects.equals(this.credentials, getLongPollHistoryResponse.credentials) && Objects.equals(this.more, getLongPollHistoryResponse.more) && Objects.equals(this.chats, getLongPollHistoryResponse.chats) && Objects.equals(this.profiles, getLongPollHistoryResponse.profiles) && Objects.equals(this.groups, getLongPollHistoryResponse.groups) && Objects.equals(this.messages, getLongPollHistoryResponse.messages) && Objects.equals(this.history, getLongPollHistoryResponse.history) && Objects.equals(this.conversations, getLongPollHistoryResponse.conversations) && Objects.equals(this.fromPts, getLongPollHistoryResponse.fromPts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetLongPollHistoryResponse{");
        sb.append("newPts=").append(this.newPts);
        sb.append(", credentials=").append(this.credentials);
        sb.append(", more=").append(this.more);
        sb.append(", chats=").append(this.chats);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", messages=").append(this.messages);
        sb.append(", history=").append(this.history);
        sb.append(", conversations=").append(this.conversations);
        sb.append(", fromPts=").append(this.fromPts);
        sb.append('}');
        return sb.toString();
    }
}
