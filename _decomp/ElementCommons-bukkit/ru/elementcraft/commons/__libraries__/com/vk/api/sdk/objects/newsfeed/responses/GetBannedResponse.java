// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetBannedResponse implements Validable
{
    @SerializedName("groups")
    private List<Long> groups;
    @SerializedName("members")
    private List<Long> members;
    
    public List<Long> getGroups() {
        return this.groups;
    }
    
    public GetBannedResponse setGroups(final List<Long> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<Long> getMembers() {
        return this.members;
    }
    
    public GetBannedResponse setMembers(final List<Long> members) {
        this.members = members;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.members, this.groups);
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
        return Objects.equals(this.members, getBannedResponse.members) && Objects.equals(this.groups, getBannedResponse.groups);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetBannedResponse{");
        sb.append("members=").append(this.members);
        sb.append(", groups=").append(this.groups);
        sb.append('}');
        return sb.toString();
    }
}
