// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.Poll;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.TopicComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCommentsExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    @Required
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<TopicComment> items;
    @SerializedName("poll")
    private Poll poll;
    @SerializedName("profiles")
    @Required
    private List<UserFull> profiles;
    @SerializedName("real_offset")
    private Integer realOffset;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetCommentsExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetCommentsExtendedResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<TopicComment> getItems() {
        return this.items;
    }
    
    public GetCommentsExtendedResponse setItems(final List<TopicComment> items) {
        this.items = items;
        return this;
    }
    
    public Poll getPoll() {
        return this.poll;
    }
    
    public GetCommentsExtendedResponse setPoll(final Poll poll) {
        this.poll = poll;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetCommentsExtendedResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public Integer getRealOffset() {
        return this.realOffset;
    }
    
    public GetCommentsExtendedResponse setRealOffset(final Integer realOffset) {
        this.realOffset = realOffset;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.realOffset, this.count, this.profiles, this.groups, this.poll, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCommentsExtendedResponse getCommentsExtendedResponse = (GetCommentsExtendedResponse)o;
        return Objects.equals(this.realOffset, getCommentsExtendedResponse.realOffset) && Objects.equals(this.count, getCommentsExtendedResponse.count) && Objects.equals(this.profiles, getCommentsExtendedResponse.profiles) && Objects.equals(this.groups, getCommentsExtendedResponse.groups) && Objects.equals(this.poll, getCommentsExtendedResponse.poll) && Objects.equals(this.items, getCommentsExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCommentsExtendedResponse{");
        sb.append("realOffset=").append(this.realOffset);
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", poll=").append(this.poll);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
