// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.ProfileItem;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetByIdObjectResponse implements Validable
{
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("profiles")
    private List<ProfileItem> profiles;
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetByIdObjectResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<ProfileItem> getProfiles() {
        return this.profiles;
    }
    
    public GetByIdObjectResponse setProfiles(final List<ProfileItem> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.profiles, this.groups);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetByIdObjectResponse getByIdObjectResponse = (GetByIdObjectResponse)o;
        return Objects.equals(this.profiles, getByIdObjectResponse.profiles) && Objects.equals(this.groups, getByIdObjectResponse.groups);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetByIdObjectResponse{");
        sb.append("profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append('}');
        return sb.toString();
    }
}
