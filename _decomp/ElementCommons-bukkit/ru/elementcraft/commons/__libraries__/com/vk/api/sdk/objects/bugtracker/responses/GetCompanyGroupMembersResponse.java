// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCompanyGroupMembersResponse implements Validable
{
    @SerializedName("profiles")
    private List<UserFull> profiles;
    @SerializedName("user_ids")
    @Required
    private List<Long> userIds;
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetCompanyGroupMembersResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public List<Long> getUserIds() {
        return this.userIds;
    }
    
    public GetCompanyGroupMembersResponse setUserIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.userIds, this.profiles);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCompanyGroupMembersResponse getCompanyGroupMembersResponse = (GetCompanyGroupMembersResponse)o;
        return Objects.equals(this.userIds, getCompanyGroupMembersResponse.userIds) && Objects.equals(this.profiles, getCompanyGroupMembersResponse.profiles);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCompanyGroupMembersResponse{");
        sb.append("userIds=").append(this.userIds);
        sb.append(", profiles=").append(this.profiles);
        sb.append('}');
        return sb.toString();
    }
}
