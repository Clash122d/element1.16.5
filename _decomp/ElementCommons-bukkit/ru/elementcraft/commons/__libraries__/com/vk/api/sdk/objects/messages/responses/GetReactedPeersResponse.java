// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.ReactionResponseItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.ReactionCounterResponseItem;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetReactedPeersResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("counters")
    @Required
    private List<ReactionCounterResponseItem> counters;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    @SerializedName("reactions")
    @Required
    private List<ReactionResponseItem> reactions;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetReactedPeersResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<ReactionCounterResponseItem> getCounters() {
        return this.counters;
    }
    
    public GetReactedPeersResponse setCounters(final List<ReactionCounterResponseItem> counters) {
        this.counters = counters;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetReactedPeersResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetReactedPeersResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public List<ReactionResponseItem> getReactions() {
        return this.reactions;
    }
    
    public GetReactedPeersResponse setReactions(final List<ReactionResponseItem> reactions) {
        this.reactions = reactions;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.counters, this.count, this.profiles, this.groups, this.reactions);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetReactedPeersResponse getReactedPeersResponse = (GetReactedPeersResponse)o;
        return Objects.equals(this.counters, getReactedPeersResponse.counters) && Objects.equals(this.count, getReactedPeersResponse.count) && Objects.equals(this.profiles, getReactedPeersResponse.profiles) && Objects.equals(this.groups, getReactedPeersResponse.groups) && Objects.equals(this.reactions, getReactedPeersResponse.reactions);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetReactedPeersResponse{");
        sb.append("counters=").append(this.counters);
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", reactions=").append(this.reactions);
        sb.append('}');
        return sb.toString();
    }
}
